package com.reftch.leetcode.solutions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests LeetCode 0007. Reverse Integer.
 */
class S0007_ReverseIntegerTest {

    private final S0007_ReverseInteger solution = new S0007_ReverseInteger();

    @Test
    @DisplayName("reverse: positive 123 -> 321")
    void reverse_positive() {
        assertThat(solution.reverse(123)).isEqualTo(321);
    }

    @Test
    @DisplayName("reverse: negative -120 -> -21 (trailing zero dropped)")
    void reverse_negative() {
        assertThat(solution.reverse(-120)).isEqualTo(-21);
    }

    @Test
    @DisplayName("reverse: zero -> 0")
    void reverse_zero() {
        assertThat(solution.reverse(0)).isZero();
    }

    @Test
    @DisplayName("reverse: overflow returns 0 (LeetCode convention)")
    void reverse_overflow() {
        assertThat(solution.reverse(1534236469)).isZero();
    }
}