package main.kotlin

import org.junit.Test
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue

class Day4Test {

    @Test
    fun all_question_marks_should_return_1() {
        assertEquals(1, getMinInstructions("????"))
    }

    @Test
    fun barcodes_with_only_one_color_should_return_1() {
        assertEquals(1, getMinInstructions("bbbbbbbb"))
    }

    @Test
    fun barcodes_with_one_color_and_question_marks_should_return_1() {
        assertEquals(1, getMinInstructions("vv??v???vvv"))
    }

    @Test
    fun barcode_with_3_instructions() {
        assertEquals(3, getMinInstructions("rgbrgbrgbr"))
    }

    @Test
    fun barcode_with_2_instructions() {
        assertEquals(2, getMinInstructions("?rv"))
    }

    @Test
    fun barcode_with_5_instructions() {
        assertEquals(5, getMinInstructions("o??v???y"))
    }

    @Test
    fun barcode_with_4_instructions() {
        assertEquals(4, getMinInstructions("??bg?v??"))
    }

    @Test
    fun barcode_with_1_instruction() {
        assertEquals(1, getMinInstructions("??b?????"))
    }
}
