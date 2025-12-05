import java.math.BigInteger
import java.security.MessageDigest

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = (Class.forName("UtilsKt")
    .getResourceAsStream("$name.txt") ?: error("Input file not found: $name.txt"))
    .bufferedReader().lines()
    .map { it.trim() }
    .toList()

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

fun <T> List<T>.peek(consumer: (T) -> Unit) = also { forEach(consumer) }

fun <T : Comparable<T>> Iterable<T>.firstIndexOfMax(): Int = iterator().firstIndexOfMax()
fun <T : Comparable<T>> Iterator<T>.firstIndexOfMax(): Int {
    if(!hasNext())
        throw NoSuchElementException()
    var index = 0
    var maxValue: T = next()
    var maxIndex = index
    while(hasNext()) {
        val v = next()
        index++
        if(v > maxValue) {
            maxValue = v
            maxIndex = index
        }
    }
    return maxIndex
}