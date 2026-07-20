package com.shunmugawalls.app

import org.junit.Assert.assertEquals
import org.junit.Test
import kotlin.math.ceil

class CalculatorTest {

    @Test
    fun testWallpaperAreaAndRolls() {
        val heightFt = 10.0
        val widthFt = 12.0
        val area = heightFt * widthFt
        assertEquals(120.0, area, 0.01)

        // Korean Wallpaper: 1 roll covers ~50 sq ft
        val rolls = ceil(area / 50.0).toInt()
        assertEquals(3, rolls)
    }

    @Test
    fun testCurtainsFabricNeeded() {
        val w = 6.0 // width in ft
        val h = 7.0 // height in ft

        val widthInches = w * 12.0
        val heightInches = h * 12.0
        assertEquals(72.0, widthInches, 0.01)
        assertEquals(84.0, heightInches, 0.01)

        // pieces calculation
        val pieces = ceil(widthInches / 20.0).toInt()
        assertEquals(4, pieces)

        val pieceHeightInches = heightInches + 13.0
        val fabricNeeded = (pieces * pieceHeightInches) / 39.3701
        assertEquals(9.85, fabricNeeded, 0.1)
    }
}
