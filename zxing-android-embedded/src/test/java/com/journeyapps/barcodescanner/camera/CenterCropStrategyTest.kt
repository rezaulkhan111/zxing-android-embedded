package com.journeyapps.barcodescanner.camera

import com.journeyapps.barcodescanner.Size
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Arrays

/**
 * 
 */
class CenterCropStrategyTest {
    private val strategy: PreviewScalingStrategy = CenterCropStrategy()

    private fun s(width: Int, height: Int): Size {
        return Size(width, height)
    }

    @Test
    fun testOrdering() {
        val sizes = Arrays.asList<Size?>(
            s(30, 40),
            s(40, 30),
            s(1000, 1000),
            s(120, 80),
            s(120, 90),
            s(120, 100),
            s(110, 80),
            s(120, 20),
            s(0, 0)
        )
        val ordered: MutableList<Size?> = strategy.getBestPreviewOrder(sizes, s(120, 90))
        val expected = Arrays.asList<Size?>(
            s(120, 90),
            s(120, 100),
            s(110, 80),
            s(120, 80),
            s(40, 30),
            s(30, 40),
            s(1000, 1000),
            s(120, 20),
            s(0, 0)
        )
        assertEquals(expected, ordered)
    }
}
