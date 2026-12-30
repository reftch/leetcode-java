package com.reftch.leetcode.solutions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests LeetCode 0014. Longest Common Prefix.
 */
class S0014_LongestCommonPrefixTest {

    private final S0014_LongestCommonPrefix solution = new S0014_LongestCommonPrefix();

    @Test
    @DisplayName("longestCommonPrefix: [flower, flow, flight] -> fl")
    void longestCommonPrefix_basic() {
        assertThat(solution.longestCommonPrefix(new String[] { "flower", "flow", "flight" }))
                .isEqualTo("fl");
    }

    @Test
    @DisplayName("longestCommonPrefix: no common prefix -> empty string")
    void longestCommonPrefix_none() {
        assertThat(solution.longestCommonPrefix(new String[] { "dog", "racecar", "car" }))
                .isEmpty();
    }

    @Test
    @DisplayName("longestCommonPrefix: single string -> the string itself")
    void longestCommonPrefix_single() {
        assertThat(solution.longestCommonPrefix(new String[] { "single" })).isEqualTo("single");
    }
}