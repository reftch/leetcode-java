package com.reftch.leetcode.solutions;

import static org.assertj.core.api.Assertions.assertThat;

import com.reftch.leetcode.model.ListNode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Tests for LeetCode 0002: Add Two Numbers.
 *
 * <p>Digits are stored in reverse order, so [2,4,3] represents 342.
 */
class S0002_TwoNumbersTest {

    private final S0002_TwoNumbers solver = new S0002_TwoNumbers();

    @Test
    @DisplayName("342 + 465 = 807")
    void addsTwoSameLengthNumbers() {
        var result = solver.addTwoNumbers(ListNode.fromArray(2, 4, 3), ListNode.fromArray(5, 6, 4));

        assertThat(result).hasToString("[7, 0, 8]");
    }

    @Test
    @DisplayName("Zero + zero = zero")
    void addsZeroPlusZero() {
        var result = solver.addTwoNumbers(ListNode.fromArray(0), ListNode.fromArray(0));

        assertThat(result).hasToString("[0]");
    }

    @Test
    @DisplayName("9999999 + 9999 carries into a new digit: [8,9,9,9,0,0,0,1]")
    void carriesIntoANewMostSignificantDigit() {
        var result = solver.addTwoNumbers(
                ListNode.fromArray(9, 9, 9, 9, 9, 9, 9),
                ListNode.fromArray(9, 9, 9, 9));

        assertThat(result).hasToString("[8, 9, 9, 9, 0, 0, 0, 1]");
    }

    @Test
    @DisplayName("Different lengths: 99 + 1 = 100")
    void handlesDifferentLengths() {
        var result = solver.addTwoNumbers(ListNode.fromArray(9, 9), ListNode.fromArray(1));

        assertThat(result).hasToString("[0, 0, 1]");
    }

    @Test
    @DisplayName("Single digit addition: 5 + 5 = 10")
    void handlesSingleDigits() {
        var result = solver.addTwoNumbers(ListNode.fromArray(5), ListNode.fromArray(5));

        assertThat(result).hasToString("[0, 1]");
    }

    @Test
    @DisplayName("No carry propagation: 123 + 456 = 579 stays 3 digits")
    void doesNotGrowListWhenNoOverflow() {
        var result = solver.addTwoNumbers(ListNode.fromArray(3, 2, 1), ListNode.fromArray(6, 5, 4));

        assertThat(result).hasToString("[9, 7, 5]");
    }

    @Test
    @DisplayName("Result list does not alias the input lists")
    void resultIsIndependentFromInputs() {
        var l1 = ListNode.fromArray(2, 4, 3);
        var l2 = ListNode.fromArray(5, 6, 4);

        var result = solver.addTwoNumbers(l1, l2);

        assertThat(l1).hasToString("[2, 4, 3]");
        assertThat(l2).hasToString("[5, 6, 4]");
        assertThat(result).isNotSameAs(l1).isNotSameAs(l2);
    }

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
            "1, 9, 0;1",        // 1 + 9 = 10
            "0, 1, 1",          // 0 + 1 = 1
            "5, 5, 0;1",        // 5 + 5 = 10
            "1, 2, 3",          // 1 + 2 = 3
    })
    @DisplayName("Parameterized single-digit cases")
    void parameterizedSingleDigitCases(int a, int b, String expected) {
        var expectedValues = java.util.Arrays.stream(expected.split(";"))
                .mapToInt(Integer::parseInt)
                .toArray();

        var result = solver.addTwoNumbers(ListNode.fromArray(a), ListNode.fromArray(b));

        assertThat(result.toArray()).isEqualTo(expectedValues);
    }
}