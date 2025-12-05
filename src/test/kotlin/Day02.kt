import Day02.isInvalidID
import kotlin.test.Test
import kotlin.test.*

object Day02Tests {
    @Test
    fun `is invalid ID`() {
        assertFalse(0L.isInvalidID())
        assertFalse(1L.isInvalidID())
        assertFalse(10L.isInvalidID())
        assertTrue(11L.isInvalidID())
        assertFalse(12L.isInvalidID())
        assertTrue(22L.isInvalidID())
        assertFalse(23L.isInvalidID())
        assertFalse(101L.isInvalidID())
        assertFalse(1001L.isInvalidID())
        assertTrue(1010L.isInvalidID())
        assertTrue(2222L.isInvalidID())
    }

    @Test
    fun `Part 1 short`() {
        assertEquals(1227775554, Day02.part1(readInput("Day02_short")))
    }

    @Test
    fun `Part 1 long`() {
        Day02.part1(readInput("Day02_long")).println()
    }

    @Test
    fun `Part 2 short`() {
        assertEquals(0, Day02.part2(readInput("Day02_short")))
    }

    @Test
    fun `Part 2 long`() {
        Day02.part2(readInput("Day02_long")).println()
    }
}
