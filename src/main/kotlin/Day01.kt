object Day01 {
    fun part1(input: List<String>): Int {
        return input
            .runningFoldIndexed(Dial(50)) { i, dial, line ->
                val steps = line.substring(1).toInt()
                when(line.first()) {
                    'L' -> dial.turnLeft(steps)
                    'R' -> dial.turnRight(steps)
                    else -> error("Invalid rotation in line $i: '${line}'")
                }
            }
            .count { it.position == 0 }
    }

    fun part2(input: List<String>): Int {
        return input
            .runningFoldIndexed(Dial(50) to 0) { i, (dial, _), line ->
                val steps = line.substring(1).toInt()
                when(line.first()) {
                    'L' -> dial.turnLeftWithZeroCrossCount(steps)
                    'R' -> dial.turnRightWithZeroCrossCount(steps)
                    else -> error("Invalid rotation in line $i: '${line}'")
                }
            }
            .sumOf { (_, zeroCrossCount) -> zeroCrossCount }
    }

    @JvmInline
    value class Dial(val position: Int) {
        fun turnLeft(steps: Int): Dial = Dial((position - steps).mod(100))
        fun turnRight(steps: Int): Dial = Dial((position + steps).mod(100))

        fun turnLeftWithZeroCrossCount(steps: Int): Pair<Dial, Int> = (position - steps)
            .let { newPosition ->
                Dial(newPosition.mod(100)) to
                newPosition.floorDiv(-100) + (if(position == 0) 0 else 1)
            }

        fun turnRightWithZeroCrossCount(steps: Int): Pair<Dial, Int> = (position + steps)
            .let { newPosition ->
                Dial(newPosition.mod(100)) to
                newPosition.floorDiv(100)
            }
    }
}
