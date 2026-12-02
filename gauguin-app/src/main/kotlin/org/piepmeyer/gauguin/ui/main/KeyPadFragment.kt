package org.piepmeyer.gauguin.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.updateLayoutParams
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.core.component.KoinComponent
import org.piepmeyer.gauguin.R
import org.piepmeyer.gauguin.game.Game
import org.piepmeyer.gauguin.ui.WindowClassCalculator
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlin.properties.Delegates

class KeyPadFragment :
    Fragment(),
    KoinComponent {
    private val game: Game by inject()
    private val viewModel: MainViewModel by inject()

    private val numbers = mutableListOf<MaterialButton>()

    private val numberButtonToDigit = mutableMapOf<MaterialButton, Int>()

    private lateinit var layoutCalculator: KeyPadLayoutCalculator
    private var layoutId by Delegates.notNull<Int>()
    private lateinit var rootView: View

    override fun onCreateView(
        inflater: LayoutInflater,
        parent: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        layoutCalculator = KeyPadLayoutCalculator(WindowClassCalculator(requireActivity()))
        layoutId = layoutCalculator.calculateLayoutId(game.grid)

        rootView = inflater.inflate(layoutId, parent, false)

        numbers += rootView.findViewById<MaterialButton>(R.id.button1)
        numbers += rootView.findViewById<MaterialButton>(R.id.button2)
        numbers += rootView.findViewById<MaterialButton>(R.id.button3)
        numbers += rootView.findViewById<MaterialButton>(R.id.button4)
        numbers += rootView.findViewById<MaterialButton>(R.id.button5)
        numbers += rootView.findViewById<MaterialButton>(R.id.button6)
        numbers += rootView.findViewById<MaterialButton>(R.id.button7)
        numbers += rootView.findViewById<MaterialButton>(R.id.button8)
        numbers += rootView.findViewById<MaterialButton>(R.id.button9)
        numbers += rootView.findViewById<MaterialButton>(R.id.button10)
        numbers += rootView.findViewById<MaterialButton>(R.id.button11)
        numbers += rootView.findViewById<MaterialButton>(R.id.button12)

        // 白い熊 fork: under the grid of a large upright screen the pad is one row of keys.
        org.piepmeyer.gauguin.ui.customui.GauguinChrome
            .keypadOneRow(parent, rootView, numbers)

        return rootView
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?,
    ) {
        numbers.forEach {
            addButtonListeners(it)
        }

        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.gameStateWithGrid.collect {
                    if (it.state == GameState.PLAYING) {
                        requireActivity().runOnUiThread {
                            if (layoutId != layoutCalculator.calculateLayoutId(game.grid)) {
                                requireActivity().recreate()
                            } else {
                                setButtonStates()
                            }
                        }
                    }

                    rootView.visibility =
                        if (it.state in listOf(GameState.PLAYING, GameState.CALCULATING_NEW_GRID)) {
                            View.VISIBLE
                        } else {
                            View.INVISIBLE
                        }
                }
            }
        }

        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.fastFinishingModeState.collect {
                    setButtonStates()
                }
            }
        }
    }

    private fun addButtonListeners(numberButton: MaterialButton) {
        // 白い熊 fork: a tap enters the number and a long-press a possible number, unless the UI
        // page's Keypad section says upstream's way round. Read at each press, so the switch
        // works at once.
        fun tapEnters() =
            org.piepmeyer.gauguin.ui.customui.GauguinChrome
                .tapEntersNumber(numberButton.context)
        // With several cells selected on the board, either press puts a possible number in all.
        fun inSelection(digit: Int) =
            org.piepmeyer.gauguin.ui.customui.BoardSelection
                .enter(numberButton, digit)
        numberButton.setOnClickListener {
            val digit = numberButtonToDigit.getValue(numberButton)
            if (inSelection(digit)) return@setOnClickListener
            if (tapEnters()) game.enterNumber(digit) else game.enterPossibleNumber(digit)
        }
        numberButton.setOnLongClickListener {
            val digit = numberButtonToDigit.getValue(numberButton)
            if (inSelection(digit)) return@setOnLongClickListener true
            if (tapEnters()) game.enterPossibleNumber(digit) else game.enterNumber(digit)
            true
        }
    }

    private fun setButtonStates() {
        // 白い熊 fork: the one-row pad has as many columns as the grid has digits.
        org.piepmeyer.gauguin.ui.customui.GauguinChrome
            .keypadOneRowColumns(rootView, numbers, game.grid.variant.possibleDigits.size)

        val visibleRows = ceil(game.grid.variant.possibleDigits.size / numberOfColumnsFromTag().toDouble()).toInt()
        val lastVisibleNumber = visibleRows * numberOfColumnsFromTag() - 1

        val digitSetting = game.grid.variant.options.digitSetting
        val digits = digitSetting.numbers.toMutableList()

        // 白い熊 fork: in the one-row pad the zero stays where the digits put it, at the left.
        if (digitSetting.zeroOnKeyPadShouldBePlacedAtLast() &&
            !org.piepmeyer.gauguin.ui.customui.GauguinChrome
                .isKeypadOneRow(rootView)
        ) {
            digits.remove(0)
            digits.add(lastVisibleNumber, 0)
        }

        val digitsIterator = digits.iterator()

        var i = 0

        numberButtonToDigit.clear()

        numbers.forEach {
            val digit = digitsIterator.next()

            numberButtonToDigit[it] = digit

            it.text = displaybleText(digit)
            it.visibility =
                when {
                    (i <= lastVisibleNumber && !game.isInFastFinishingMode()) -> View.VISIBLE
                    (i <= lastVisibleNumber && game.isInFastFinishingMode()) -> View.INVISIBLE
                    else -> View.GONE
                }
            it.isEnabled =
                game.grid.variant.possibleDigits
                    .contains(digit)
            i++
        }

        val padding = layoutCalculator.calculateLayoutMarginBottom(game.grid)
        rootView.updateLayoutParams<ViewGroup.MarginLayoutParams> { }
        rootView.setPaddingRelative(0, padding, 0, padding)
        rootView.invalidate()
    }

    private fun numberOfColumnsFromTag(): Int {
        val tag = rootView.tag.toString()

        return if (tag.startsWith("$TAG_NAME_KEY_PAD_COLUMNS=")) {
            tag.substringAfter("=").toInt()
        } else {
            3
        }
    }

    private fun displaybleText(digit: Int): String {
        var text =
            game.grid.variant.options.numeralSystem
                .displayableString(digit)

        if (text.length > 4) {
            val cutTextIndex = (text.length / 2 + 0.4).roundToInt()

            text = "${text.subSequence(0, cutTextIndex)}\n${
                text.subSequence(
                    cutTextIndex,
                    text.length,
                )
            }"
        }

        return text
    }

    companion object {
        const val TAG_NAME_KEY_PAD_COLUMNS = "keypad_columns"
    }
}
