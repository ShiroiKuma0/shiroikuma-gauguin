package org.piepmeyer.gauguin.ui.customui

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import org.piepmeyer.gauguin.R
import org.piepmeyer.gauguin.ui.customui.chrome.Pills
import org.piepmeyer.gauguin.ui.customui.chrome.SkDialogs
import org.piepmeyer.gauguin.ui.customui.chrome.SkIcons
import org.piepmeyer.gauguin.ui.customui.chrome.SkRole
import org.piepmeyer.gauguin.ui.customui.chrome.SkRoles

/**
 * The app-language picker, in the form the black-yellow-theme skill settles for it (2026-11-27).
 * From top to bottom:
 *
 *  - the title, with the globe;
 *  - 日本語, then English, as two full-width outlined pills that never scroll — the current one
 *    thick (3 dp, bold, filled mark), the other thin; both thin when the language is neither;
 *  - one framed, rounded box that scrolls by itself: "System default" first, with a globe, then
 *    the other listed languages by their own name, as plain rows with 1 px hairlines; the
 *    current row sits in a thick pill, with no hairline touching it;
 *  - the Cancel pill.
 *
 * Each pill and row, left to right: the selection ring, the flag (a bundled image), the
 * language's name in its own language over its country in dim gold, and at the right the tag in
 * dim-gold monospace — at the right also for a right-to-left language.
 *
 * Every colour is a role. The rows are drawn here, so the dialog's own styling pass leaves them alone.
 */
object LanguagePickerDialog {
    fun show(
        context: Context,
        onPick: (String) -> Unit,
    ) {
        val current = GauguinLanguage.tag(context)
        val listed = GauguinLanguage.listedTags(context)
        val pinned = listOf(GauguinLanguage.PINNED_JAPANESE, GauguinLanguage.PINNED_ENGLISH)
        // a language chosen earlier that is no longer listed stays in force and is shown
        val others =
            (listed - pinned.toSet() + listOfNotNull(current.takeIf { it.isNotEmpty() && it !in listed }))
                .map { GauguinLanguage.Entry(it) }
                .sortedWith(compareBy({ it.name.lowercase(it.locale) }, { it.tag }))
        val face = GauguinFonts.typeface(context, GauguinUiConfig(context).fontFamily)

        fun dp(value: Float): Int = Pills.dp(context, value)

        lateinit var dialog: AlertDialog

        fun choose(tag: String) {
            dialog.dismiss()
            if (tag != current) onPick(tag)
        }

        val content =
            LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16f), dp(8f), dp(16f), 0)
                SkDialogs.keep(this)
            }
        for (tag in pinned) {
            content.addView(
                row(context, GauguinLanguage.Entry(tag), tag == current, pill = true, face) { choose(tag) },
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = dp(6f)
                },
            )
        }

        val rows =
            LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(6f), dp(6f), dp(6f), dp(6f))
            }
        var currentRow: View? = null
        // "System default" has no country and no tag: the app follows the phone
        val entries: List<GauguinLanguage.Entry?> = listOf<GauguinLanguage.Entry?>(null) + others
        entries.forEachIndexed { index, entry ->
            val tag = entry?.tag.orEmpty()
            val isCurrent = tag == current
            val previousIsCurrent = index > 0 && entries[index - 1]?.tag.orEmpty() == current
            // a hairline between two rows, inset to the box, none touching the current row's pill
            if (index > 0 && !isCurrent && !previousIsCurrent) {
                rows.addView(
                    View(context).apply { setBackgroundColor(SkRoles[SkRole.LIST_DIVIDER]) },
                    LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 1).apply {
                        leftMargin = dp(10f)
                        rightMargin = dp(10f)
                    },
                )
            }
            val view = row(context, entry, isCurrent, pill = isCurrent, face) { choose(tag) }
            if (isCurrent) currentRow = view
            rows.addView(view, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        }
        val scroll =
            ScrollView(context).apply {
                addView(rows)
                isVerticalScrollBarEnabled = false
            }
        content.addView(
            LinearLayout(context).apply {
                background =
                    GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = dp(18f).toFloat()
                        setStroke(dp(1.25f).coerceAtLeast(1), SkRoles[SkRole.DIALOG_FRAME])
                    }
                val inset = dp(2f)
                setPadding(inset, inset, inset, inset)
                addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
            },
            // the box takes what the pinned pair and the buttons leave, and scrolls inside it
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f).apply { topMargin = dp(4f) },
        )

        dialog =
            AlertDialog
                .Builder(context)
                .setCustomTitle(title(context, face))
                .setView(content)
                .setNegativeButton(android.R.string.cancel, null)
                .create()
        dialog.show()
        // open with the current row in view
        currentRow?.let { row -> scroll.post { scroll.scrollTo(0, (row.top - dp(48f)).coerceAtLeast(0)) } }
    }

    /** The title: the globe in the section's colour, then "App language" */
    private fun title(
        context: Context,
        face: Typeface?,
    ): View =
        TextView(context).apply {
            setText(R.string.sk_section_language)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f)
            setTextColor(SkRoles[SkRole.DIALOG_TITLE])
            typeface = face
            gravity = Gravity.CENTER_VERTICAL
            setPadding(Pills.dp(context, 24f), Pills.dp(context, 20f), Pills.dp(context, 24f), Pills.dp(context, 6f))
            compoundDrawablePadding = Pills.dp(context, 10f)
            setCompoundDrawablesRelativeWithIntrinsicBounds(
                SkIcons.drawable(context, SkIcons.Icon.GLOBE, SkRoles[SkRole.SECTION_WORDS], 25f),
                null,
                null,
                null,
            )
            SkDialogs.keep(this)
        }

    /** One language; a null [entry] is "System default", with the globe */
    private fun row(
        context: Context,
        entry: GauguinLanguage.Entry?,
        isCurrent: Boolean,
        pill: Boolean,
        face: Typeface?,
        onClick: () -> Unit,
    ): View {
        fun dp(value: Float): Int = Pills.dp(context, value)
        val text = SkRoles[SkRole.DIALOG_TEXT]
        val dim = SkRoles[SkRole.NOTE]
        val frame = SkRoles[SkRole.DIALOG_BUTTON_FRAME]

        val row =
            LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                // one geometry for every language: ring, flag, name, tag — left to right
                layoutDirection = View.LAYOUT_DIRECTION_LTR
                setPadding(dp(14f), dp(7f), dp(16f), dp(7f))
                minimumHeight = dp(46f)
                isClickable = true
                isFocusable = true
                background =
                    if (pill) {
                        Pills.background(context, frame, main = isCurrent)
                    } else {
                        RippleDrawable(ColorStateList.valueOf(SkRoles.ripple(frame)), null, ColorDrawable(Color.WHITE))
                    }
                setOnClickListener { onClick() }
            }

        row.addView(
            View(context).apply { background = ring(context, isCurrent) },
            LinearLayout.LayoutParams(dp(18f), dp(18f)),
        )
        row.addView(
            ImageView(context).apply { setImageResource(entry?.flag ?: R.drawable.sk_flag_globe) },
            LinearLayout.LayoutParams(dp(27f), dp(25.5f)).apply {
                leftMargin = dp(12f)
                rightMargin = dp(12f)
            },
        )

        val names =
            LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                layoutDirection = View.LAYOUT_DIRECTION_LTR
            }
        names.addView(
            TextView(context).apply {
                this.text = entry?.name ?: context.getString(R.string.sk_set_lang_system)
                setTextColor(text)
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
                typeface = if (isCurrent) Typeface.create(face, Typeface.BOLD) else face
                textAlignment = View.TEXT_ALIGNMENT_VIEW_START
            },
        )
        val country = entry?.countryName.orEmpty()
        if (country.isNotEmpty()) {
            names.addView(
                TextView(context).apply {
                    this.text = country
                    setTextColor(dim)
                    setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
                    typeface = face
                    textAlignment = View.TEXT_ALIGNMENT_VIEW_START
                },
            )
        }
        row.addView(names, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))

        if (entry != null) {
            row.addView(
                TextView(context).apply {
                    this.text = entry.shownTag
                    setTextColor(dim)
                    setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
                    typeface = Typeface.MONOSPACE
                    gravity = Gravity.END
                    textDirection = View.TEXT_DIRECTION_LTR
                },
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    leftMargin = dp(12f)
                },
            )
        }
        return row
    }

    /** The selection mark: a ring, with a dot on the current row */
    private fun ring(
        context: Context,
        on: Boolean,
    ): Drawable {
        val density = context.resources.displayMetrics.density
        val color = if (on) SkRoles[SkRole.MARK_ON] else SkRoles[SkRole.SWITCH_OFF]
        val outline =
            GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setStroke((2 * density).toInt(), color)
            }
        if (!on) return outline
        val dot =
            GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(color)
            }
        val inset = (5 * density).toInt()
        return LayerDrawable(arrayOf(outline, dot)).apply { setLayerInset(1, inset, inset, inset, inset) }
    }
}
