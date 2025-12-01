import kotlin.test.Test
import kotlin.test.assertEquals

object Day01Tests {
    @Test
    fun `turn dial left`() {
        assertEquals(45, Day01.Dial(50).turnLeft(5).position)
        assertEquals(95, Day01.Dial(50).turnLeft(55).position)
    }

    @Test
    fun `turn dial right`() {
        assertEquals(55, Day01.Dial(50).turnRight(5).position)
        assertEquals( 5, Day01.Dial(50).turnRight(55).position)
    }

    @Test
    fun `Part 1 short`() {
        assertEquals(3, Day01.part1(readInput("Day01_short")))
    }

    @Test
    fun `Part 1 long`() {
        Day01.part1(readInput("Day01_long")).println()
    }

    @Test
    fun `turn dial with zero cross count`() {
        assertEquals(0, Day01.Dial(50).turnRightWithZeroCrossCount(10).second)
        assertEquals(10, Day01.Dial(50).turnRightWithZeroCrossCount(1000).second)
        assertEquals( 0, Day01.Dial(50).turnLeftWithZeroCrossCount(10).second)
        assertEquals( 1, Day01.Dial(50).turnLeftWithZeroCrossCount(100).second)

        assertEquals(0, Day01.Dial(0).turnRightWithZeroCrossCount(1).second)
        assertEquals( 0, Day01.Dial(0).turnLeftWithZeroCrossCount(1).second)
    }

    @Test
    fun `Part 2 short`() {
        assertEquals(6, Day01.part2(readInput("Day01_short")))
    }

    @Test
    fun `Part 2 long`() {
        Day01.part2(readInput("Day01_long")).println()
    }
}
