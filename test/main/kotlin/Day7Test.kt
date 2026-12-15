package main.kotlin

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day7Test {

    @Test
    fun should_handle_exact_coordinate() {
        assertEquals(Pos2d(100, 50), applyInstructionForPart1("A is at 100,50"))
    }

    /*@Test
    fun should_handle_from_coordinate() {
        assertEquals(
            Pos2d(20, 30),
            day7(listOf("SHOVEL is +10,-10 from A", "A is at 10,40"))
        )
    }*/
}