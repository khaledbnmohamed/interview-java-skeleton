package com.interview;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void testPlusOperation() {
        var result = solution.evaluate("53-");
        assertEquals(2, result);
    }

    @Test
    void testPlusOperationAndMinus() {
        var result = solution.evaluate("53-5+");
        assertEquals(7, result);
    }

    @Test
    void iLLegalParams() {
        assertThrows(IllegalArgumentException.class, () -> solution.evaluate("53#"));
    }

    @Test
    void onlySymbols() {
        assertThrows(IllegalArgumentException.class, () -> solution.evaluate("***"));
    }

    @Test
    void testOneItem() {
        var result = solution.evaluate("5");
        assertEquals(5, result);
    }


    @Test
    void testWrongItem() {
        assertThrows(IllegalArgumentException.class, () -> solution.evaluate("khaled"));
    }

    @Test
    void testEmptyString() {
        assertThrows(IllegalArgumentException.class, () -> solution.evaluate(""));
    }

//    @Test
//    void WrongInput() {
//        var result = solution.evaluate("53");
//        assertEquals(7, result);
//    }
}
