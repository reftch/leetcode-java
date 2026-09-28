package com.reftch.leetcode.solutions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests for LeetCode 20. Valid Parentheses (instance method).
 */
class ValidParenthesesSolutionTest {

    private final ValidParenthesesSolution solution = new ValidParenthesesSolution();

    @Test
    @DisplayName("isValid: simple pair \"()\" -> true")
    void isValid_simplePair() {
        assertThat(solution.isValid("()")).isTrue();
    }

    @Test
    @DisplayName("isValid: multiple pairs \"()[]{}\" -> true")
    void isValid_multiplePairs() {
        assertThat(solution.isValid("()[]{}")).isTrue();
    }

    @Test
    @DisplayName("isValid: mismatched pair \"(]\" -> false")
    void isValid_mismatchedPair() {
        assertThat(solution.isValid("(]")).isFalse();
    }

    @Test
    @DisplayName("isValid: nested valid \"([])\" -> true")
    void isValid_nestedValid() {
        assertThat(solution.isValid("([])")).isTrue();
    }

    @Test
    @DisplayName("isValid: interleaved invalid \"([)]\" -> false")
    void isValid_interleavedInvalid() {
        assertThat(solution.isValid("([)]")).isFalse();
    }

    @Test
    @DisplayName("isValid: unclosed opener \"(\" -> false")
    void isValid_unclosedOpener() {
        assertThat(solution.isValid("(")).isFalse();
    }

    @Test
    @DisplayName("isValid: unmatched closer \")\" -> false")
    void isValid_unmatchedCloser() {
        assertThat(solution.isValid(")")).isFalse();
    }

    @Test
    @DisplayName("isValid: deeply nested \"{[()]}\" -> true")
    void isValid_deeplyNested() {
        assertThat(solution.isValid("{[()]}")).isTrue();
    }

    @Test
    @DisplayName("isValid: extra closer \"()}\" -> false")
    void isValid_extraCloser() {
        assertThat(solution.isValid("()}")).isFalse();
    }

    @Test
    @DisplayName("isValid: invalid character \"(a)\" -> false")
    void isValid_invalidCharacter() {
        assertThat(solution.isValid("(a)")).isFalse();
    }
}
