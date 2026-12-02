package org.piepmeyer.gauguin.ui.grid

import android.graphics.Canvas
import android.graphics.CornerPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import org.piepmeyer.gauguin.grid.GridCell
import org.piepmeyer.gauguin.options.NumeralSystem
import kotlin.math.min

class GridCellUI(
    val cell: GridCell,
    private val paintHolder: GridPaintHolder,
) {
    var westPixel: Float = 0f
        private set
    var northPixel: Float = 0f
        private set
    private val eastPixel: Float
        get() = westPixel + cellSize.first
    private val southPixel: Float
        get() = northPixel + cellSize.second

    private val possibleNumbersDrawer = GridCellUIPossibleNumbersDrawer(this, paintHolder)
    private var cellSize = Pair(0f, 0f)

    fun onDraw(
        canvas: Canvas,
        grid: GridUI,
        cellSize: Pair<Float, Float>,
        padding: Pair<Int, Int>,
        layoutDetails: GridLayoutDetails,
        fastFinishMode: Boolean,
        showBadMaths: Boolean,
        markDuplicatedInRowOrColumn: Boolean,
    ) {
        this.cellSize = cellSize
        this.westPixel = padding.first + cellSize.first * cell.column
        this.northPixel = padding.second + cellSize.second * cell.row

        drawCellBackground(canvas, grid, layoutDetails, showBadMaths, markDuplicatedInRowOrColumn, fastFinishMode)

        if (grid.grid.getCellAt(cell.row, cell.column + 1) != null &&
            cell.cage == grid.grid.getCage(cell.row, cell.column + 1)
        ) {
            canvas.drawLine(
                westPixel + cellSize.first,
                northPixel + layoutDetails.innerGridWidth(),
                westPixel + cellSize.first,
                northPixel + cellSize.second - layoutDetails.innerGridWidth(),
                layoutDetails.innerGridPaint(),
            )
        }
        if (grid.grid.getCellAt(cell.row + 1, cell.column) != null &&
            cell.cage == grid.grid.getCage(cell.row + 1, cell.column)
        ) {
            canvas.drawLine(
                westPixel + layoutDetails.innerGridWidth(),
                northPixel + cellSize.second,
                westPixel + cellSize.first - layoutDetails.innerGridWidth(),
                northPixel + cellSize.second,
                layoutDetails.innerGridPaint(),
            )
        }
    }

    fun onDrawForeground(
        canvas: Canvas,
        cellSize: Pair<Float, Float>,
        gridUi: GridUI,
        padding: Pair<Int, Int>,
        layoutDetails: GridLayoutDetails,
        fastFinishMode: Boolean,
        numeralSystem: NumeralSystem,
        markDuplicatedInRowOrColumn: Boolean,
    ) {
        this.cellSize = cellSize
        this.westPixel = padding.first + cellSize.first * cell.column
        this.northPixel = padding.second + cellSize.second * cell.row

        drawSelectionRect(canvas, layoutDetails)
        drawCellValue(canvas, cellSize, fastFinishMode, numeralSystem)

        if (cell.possibles.isNotEmpty()) {
            val invalidPossibles =
                if (markDuplicatedInRowOrColumn) {
                    cell.possibles.filter {
                        gridUi.grid.isUserValueUsedInSameColumn(cell.cellNumber, it) ||
                            gridUi.grid.isUserValueUsedInSameRow(cell.cellNumber, it)
                    }
                } else {
                    emptyList()
                }

            possibleNumbersDrawer.drawPossibleNumbers(
                canvas,
                gridUi.grid.variant,
                invalidPossibles,
                cellSize,
                layoutDetails,
                fastFinishMode,
                numeralSystem,
            )
        }
    }

    private fun drawCellValue(
        canvas: Canvas,
        cellSize: Pair<Float, Float>,
        fastFinishMode: Boolean,
        numeralSystem: NumeralSystem,
    ) {
        cell.userValue?.let { userValue ->
            val number = numeralSystem.displayableString(userValue)

            val averageCellLength = min(cellSize.first, cellSize.second)

            val paint: Paint = paintHolder.cellValuePaint(cell, fastFinishMode)
            // 白い熊 fork: the entered number's size follows the house UI setting (1.0 at its default).
            val valueSizeFactor =
                if (paintHolder.uiConfig.customUiActive) {
                    paintHolder.uiConfig.int(org.piepmeyer.gauguin.ui.customui.GauguinUiConfig.VALUE_SIZE) / 100f
                } else {
                    1f
                }
            val textSize =
                when (number.length) {
                    1 -> (averageCellLength * 3f / 4)
                    2 -> (averageCellLength * 5f / 8)
                    else -> (averageCellLength * 7f / 6 / number.length)
                } * valueSizeFactor

            paint.textSize = textSize
            paint.textAlign = Paint.Align.CENTER
            paint.isFakeBoldText = (number.length > 2)

            val topOffset = cellSize.second / 2 + textSize * 2 / 5

            canvas.drawText(
                number,
                westPixel + cellSize.first / 2,
                northPixel + topOffset,
                paint,
            )
        }
    }

    private fun drawCellBackground(
        canvas: Canvas,
        grid: GridUI,
        layoutDetails: GridLayoutDetails,
        showBadMaths: Boolean,
        markDuplicatedInRowOrColumn: Boolean,
        fastFinishMode: Boolean,
    ) {
        val badMathInCage = showBadMaths && !cell.cage().isUserMathCorrect()

        val paint = paintHolder.cellBackgroundPaint(cell, badMathInCage, markDuplicatedInRowOrColumn, fastFinishMode) ?: return

        if (paintHolder.isSelectionShade(paint)) {
            drawSelectionShade(canvas, grid, layoutDetails, paint)
            return
        }

        drawCellRect(layoutDetails, paint, canvas)
    }

    /**
     * 白い熊 fork: the shade of a selected cell (2026-12-02). It fills the cell up to the cage's
     * frame and, towards a neighbour of the same cage, up to the cell's edge — so that selected
     * cells lying side by side in a cage form one band.
     */
    private fun drawSelectionShade(
        canvas: Canvas,
        grid: GridUI,
        layoutDetails: GridLayoutDetails,
        paint: Paint,
    ) {
        fun sameCage(
            rowStep: Int,
            columnStep: Int,
        ): Boolean {
            val row = cell.row + rowStep
            val column = cell.column + columnStep
            if (row < 0 || column < 0 || row >= grid.grid.gridSize.height || column >= grid.grid.gridSize.width) return false
            return cell.cage == grid.grid.getCage(row, column)
        }

        val north = sameCage(-1, 0)
        val south = sameCage(1, 0)
        val west = sameCage(0, -1)
        val east = sameCage(0, 1)

        val inset = layoutDetails.offsetDistance().toFloat()
        val radius = layoutDetails.gridPaintRadius()
        val rect =
            RectF(
                westPixel + if (west) 0f else inset,
                northPixel + if (north) 0f else inset,
                eastPixel - if (east) 0f else inset,
                southPixel - if (south) 0f else inset,
            )

        fun corner(
            first: Boolean,
            second: Boolean,
        ) = if (!first && !second) radius else 0f

        val northWest = corner(north, west)
        val northEast = corner(north, east)
        val southEast = corner(south, east)
        val southWest = corner(south, west)
        val path = Path()
        path.addRoundRect(
            rect,
            floatArrayOf(northWest, northWest, northEast, northEast, southEast, southEast, southWest, southWest),
            Path.Direction.CW,
        )

        // where the cage turns a corner around a foreign cell, its frame cuts this cell's corner
        fun cut(
            rowStep: Int,
            columnStep: Int,
        ) {
            if (!sameCage(rowStep, 0) || !sameCage(0, columnStep) || sameCage(rowStep, columnStep)) return
            val x = if (columnStep < 0) westPixel else eastPixel - inset
            val y = if (rowStep < 0) northPixel else southPixel - inset
            path.op(Path().apply { addRect(x, y, x + inset, y + inset, Path.Direction.CW) }, Path.Op.DIFFERENCE)
        }
        cut(-1, -1)
        cut(-1, 1)
        cut(1, -1)
        cut(1, 1)

        paint.pathEffect = null
        canvas.drawPath(path, paint)
    }

    private fun drawSelectionRect(
        canvas: Canvas,
        layoutDetails: GridLayoutDetails,
    ) {
        val paint = paintHolder.cellForegroundPaint(cell) ?: return

        drawCellRect(layoutDetails, paint, canvas)
    }

    private fun drawCellRect(
        layoutDetails: GridLayoutDetails,
        paint: Paint,
        canvas: Canvas,
    ) {
        val offsetDistance = layoutDetails.offsetDistance()

        paint.strokeJoin = Paint.Join.ROUND
        paint.strokeWidth = offsetDistance.toFloat()
        paint.pathEffect = CornerPathEffect(layoutDetails.gridPaintRadius())

        canvas.drawRect(
            RectF(
                westPixel + offsetDistance,
                northPixel + offsetDistance,
                eastPixel - offsetDistance,
                southPixel - offsetDistance,
            ),
            paint,
        )
    }
}
