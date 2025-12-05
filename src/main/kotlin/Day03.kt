object Day03 {
    fun part1(input: List<String>): Int {
        return input
            .map { it.map { it.digitToInt() } }
            .sumOf { bank -> maxJoltage(bank) }
    }

    fun maxJoltage(bank: List<Int>): Int {
        val i1 = bank.subList(0, bank.size-1).firstIndexOfMax()
        val i2 = i1+1 + bank.subList(i1+1, bank.size).firstIndexOfMax()
        return bank[i1]*10 + bank[i2]
    }

    fun part2(input: List<String>): Long {
        return TODO()
    }
}