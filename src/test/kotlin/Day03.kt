import kotlin.test.*

object Day03Tests {
    @Test
    fun `maxJoltage`() {
        assertEquals(32, Day03.maxJoltage(listOf(1, 3, 2, 1)))
        assertEquals(66, Day03.maxJoltage(listOf(5, 6, 6, 5)))
        assertEquals(89, Day03.maxJoltage(listOf(7, 8, 7, 9)))
        assertEquals(98, Day03.maxJoltage(listOf(9, 7, 8, 7)))
    }

    @Test
    fun `Part 1 short`() {
        assertEquals(357, Day03.part1(readInput("Day03_short")))
    }

    @Test
    fun `Part 1 long`() {
        Day03.part1(readInput("Day03_long")).println()
    }

    @Test
    fun `Part 2 short`() {
        assertEquals(4174379265L, Day03.part2(readInput("Day03_short")))
    }

    @Test
    fun `Part 2 long`() {
        Day03.part2(readInput("Day03_long")).println()
    }
}
