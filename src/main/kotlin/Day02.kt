object Day02 {
    fun part1(input: List<String>): Long {
        return input
            .flatMap { it.split(',') }
            .filter { it.isNotEmpty() }
            .flatMap {
                val (startIncl, stopIncl) = it.split('-', limit=2).map { it.toLong() }
                startIncl .. stopIncl
            }
            .filter { it.isInvalidID() }
            .sum()
    }

    fun Long.isInvalidID(): Boolean = this.toString()
        .let {
            (it.length % 2 == 0) &&
            (it.startsWith(it.substring(it.length / 2)))
        }

    fun part2(input: List<String>): Long {
        return TODO()
    }
}