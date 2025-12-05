import org.junit.jupiter.api.assertThrows
import kotlin.test.*

class Utils {
    @Test
    fun indexOfMax() {
        assertThrows<NoSuchElementException> { emptyList<Int>().firstIndexOfMax() }
        assertEquals(0, listOf(1).firstIndexOfMax())
        assertEquals(0, listOf(1, 1).firstIndexOfMax())
        assertEquals(1, listOf(1, 2).firstIndexOfMax())
        assertEquals(2, listOf(1, 1, 2, 2).firstIndexOfMax())
        assertEquals(0, listOf(2, 1, 2, 2).firstIndexOfMax())
        assertEquals(2, listOf(1, 2, 3, 1).firstIndexOfMax())
    }
}