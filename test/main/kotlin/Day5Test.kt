package main.kotlin

import org.junit.Test
import org.junit.jupiter.api.Assertions.assertEquals

class Day5Test {

    @Test
    fun button_0_test() {
        assertEquals(191, button0(101))
    }

    @Test
    fun button_1_test() {
        assertEquals(173, button1(123))
    }

    @Test
    fun button_2_test() {
        assertEquals(909, button2(101))
    }

    @Test
    fun button_3_test() {
        assertEquals(72, button3(12))
        assertEquals(9900, button3(9900))
    }

    @Test
    fun button_4_test() {
        assertEquals(127, button4(12))
        assertEquals(7, button4(0))
        assertEquals(9995, button4(9995))
    }

    @Test
    fun button_5_test() {
        assertEquals(12, button5(123))
        assertEquals(0, button5(1))
        assertEquals(0, button5(0))
    }

    @Test
    fun button_6_test() {
        assertEquals(125, button6(12))
        assertEquals(5, button6(0))
        assertEquals(1234, button4(1234))
    }

    @Test
    fun button_7_test() {
        assertEquals(108, button7(12))
        assertEquals(0, button7(0))
        assertEquals(2000, button7(2000))
    }

    @Test
    fun button_8_test() {
        assertEquals(6, button8(12))
        assertEquals(6, button8(13))
    }
}