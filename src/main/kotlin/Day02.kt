object Day02 {
    fun part1(input: List<String>): Long {
        return input.sumInvalidKeys(this::isInvalidIDv1)
    }

    fun isInvalidIDv1(value: Long): Boolean = value.toString()
        .let {
            (it.length % 2 == 0) &&
            (it.startsWith(it.substring(it.length / 2)))
        }

    fun part2(input: List<String>): Long {
        return input.sumInvalidKeys(this::isInvalidIDv2)
    }

    fun isInvalidIDv2(value: Long): Boolean = value.toString()
        .let {
            (1 .. (it.length/2)).any { i ->
                it.length % i == 0 &&
                it == it.substring(0, i).repeat(it.length / i)
            }
        }

    fun List<String>.sumInvalidKeys(
        isInvalid: (id: Long) -> Boolean
    ): Long = this
        .flatMap { it.split(',') }
        .filter { it.isNotEmpty() }
        .flatMap {
            val (startIncl, stopIncl) = it.split('-', limit=2).map { it.toLong() }
            startIncl .. stopIncl
        }
        .filter(isInvalid)
        .sum()
}