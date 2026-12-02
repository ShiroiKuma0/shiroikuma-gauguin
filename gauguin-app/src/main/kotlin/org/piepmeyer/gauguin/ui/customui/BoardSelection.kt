package org.piepmeyer.gauguin.ui.customui

import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import org.koin.core.context.GlobalContext
import org.piepmeyer.gauguin.game.Game
import org.piepmeyer.gauguin.grid.Grid
import org.piepmeyer.gauguin.grid.GridCell
import kotlin.math.abs

/**
 * Several cells of the board selected at once (白い熊, 2026-12-02), so that one press on a key
 * of the number pad puts that number into all of them as a possible number.
 *
 *  - **Slide** over the board: every cell the finger passes is selected.
 *  - **Long-press** a cell: the board keeps its selection, and every further tap adds the cell
 *    tapped — or takes it out again. A second long-press ends that and leaves the one cell.
 *
 * The selection is upstream's own mark on a cell, `isSelected`, set on more than one; the grid's
 * `selectedCell` is the cell touched last. Upstream's long-press on a cell (enter the only
 * possible number, copy the last possible numbers) gives way to this while the switch in the UI
 * page's Grid section is on. Not in the fast finishing mode, where a touch enters a number.
 */
object BoardSelection {
    /** After a long-press: taps add to the selection instead of replacing it */
    private var adding = false
    private var addingGrid: Grid? = null

    private var downCell: GridCell? = null
    private var downX = 0f
    private var downY = 0f
    private var sliding = false

    private fun game(): Game? = runCatching { GlobalContext.get().get<Game>() }.getOrNull()

    private fun active(
        view: View,
        grid: Grid,
    ): Game? {
        if (!GauguinUiConfig(view.context).bool(GauguinUiConfig.GRID_MULTI_SELECT)) return null
        val game = game() ?: return null
        // the board of the game only, not a preview of a grid
        if (game.grid !== grid || !grid.isActive || game.isInFastFinishingMode()) return null
        return game
    }

    /**
     * Every touch of the board comes here first. True: the touch was dealt with, and upstream's
     * own handling — select the one cell touched — is left out.
     */
    fun onTouch(
        view: View,
        grid: Grid,
        event: MotionEvent,
        cellAt: (MotionEvent) -> GridCell?,
    ): Boolean {
        active(view, grid) ?: return false
        if (addingGrid !== grid) adding = false

        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                sliding = false
                downCell = cellAt(event)
                downX = event.x
                downY = event.y
                val cell = downCell ?: return false
                if (!adding) {
                    // upstream selects the cell; what a slide left selected goes first
                    grid.cells.forEach { it.isSelected = false }
                    grid.selectedCell = null
                    return false
                }
                cell.isSelected = !cell.isSelected
                grid.selectedCell = if (cell.isSelected) cell else grid.cells.lastOrNull { it.isSelected }
                if (grid.selectedCell == null) adding = false
                view.invalidate()
                return true
            }

            MotionEvent.ACTION_MOVE -> {
                val cell = cellAt(event) ?: return sliding
                val start = downCell ?: return false
                if (!sliding) {
                    val slop = ViewConfiguration.get(view.context).scaledTouchSlop
                    if (cell === start || (abs(event.x - downX) < slop && abs(event.y - downY) < slop)) return false
                    sliding = true
                    view.cancelLongPress()
                    view.parent?.requestDisallowInterceptTouchEvent(true)
                    start.isSelected = true
                }
                if (!cell.isSelected || grid.selectedCell !== cell) {
                    cell.isSelected = true
                    grid.selectedCell = cell
                    view.invalidate()
                }
                return true
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                val was = sliding
                sliding = false
                return was
            }
        }
        return false
    }

    /** A long-press on the board. True: taken here; false: upstream's long-press applies */
    fun onLongPress(
        view: View,
        grid: Grid,
    ): Boolean {
        active(view, grid) ?: return false
        if (sliding) return true
        val cell = downCell ?: return false
        if (adding && addingGrid === grid) {
            adding = false
            grid.cells.forEach { it.isSelected = false }
        } else {
            adding = true
            addingGrid = grid
        }
        cell.isSelected = true
        grid.selectedCell = cell
        view.invalidate()
        return true
    }

    /**
     * A press on a key of the number pad. With several cells selected the number goes into all
     * of them as a possible number — true; with one or none, the key does what it always does.
     */
    fun enter(
        view: View,
        digit: Int,
    ): Boolean {
        val game = game() ?: return false
        active(view, game.grid) ?: return false
        val cells = game.grid.cells.filter { it.isSelected }
        if (cells.size < 2) return false
        game.enterPossibleNumberInCells(cells, digit)
        return true
    }
}
