import Day02.isInvalidIDv1
import Day02.isInvalidIDv2
import kotlin.test.*

object Day02Tests {
    @Test
    fun `is invalid ID part 1`() {
        assertFalse(isInvalidIDv1(0L))
        assertFalse(isInvalidIDv1(1L))
        assertFalse(isInvalidIDv1(10L))
        assertTrue(isInvalidIDv1(11L))
        assertFalse(isInvalidIDv1(12L))
        assertTrue(isInvalidIDv1(22L))
        assertFalse(isInvalidIDv1(23L))
        assertFalse(isInvalidIDv1(101L))
        assertFalse(isInvalidIDv1(1001L))
        assertTrue(isInvalidIDv1(1010L))
        assertTrue(isInvalidIDv1(2222L))
        assertFalse(isInvalidIDv1(101010L))
        assertFalse(isInvalidIDv1(123123123L))
        assertFalse(isInvalidIDv1(1212121212L))
        assertFalse(isInvalidIDv1(7777777L))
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
    fun `is invalid ID part 2`() {
        assertFalse(isInvalidIDv2(0L))
        assertFalse(isInvalidIDv2(1L))
        assertFalse(isInvalidIDv2(10L))
        assertTrue(isInvalidIDv2(11L))
        assertFalse(isInvalidIDv2(12L))
        assertTrue(isInvalidIDv2(22L))
        assertFalse(isInvalidIDv2(23L))
        assertFalse(isInvalidIDv2(101L))
        assertFalse(isInvalidIDv2(1001L))
        assertTrue(isInvalidIDv2(1010L))
        assertTrue(isInvalidIDv2(2222L))
        assertTrue(isInvalidIDv2(101010L))
        assertTrue(isInvalidIDv2(123123123L))
        assertTrue(isInvalidIDv2(1212121212L))
        assertTrue(isInvalidIDv2(7777777L))
    }

    @Test
    fun `Part 2 short`() {
        assertEquals(4174379265L, Day02.part2(readInput("Day02_short")))
    }

    @Test
    fun `Part 2 long`() {
        Day02.part2(readInput("Day02_long")).println()
    }
}
