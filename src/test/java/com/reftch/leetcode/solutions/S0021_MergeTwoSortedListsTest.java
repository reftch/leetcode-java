package com.reftch.leetcode.solutions;

import static org.assertj.core.api.Assertions.assertThat;

import com.reftch.leetcode.model.ListNode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests LeetCode 0021. Merge Two Sorted Lists.
 */
class S0021_MergeTwoSortedListsTest {

    private final S0021_MergeTwoSortedLists solution = new S0021_MergeTwoSortedLists();

    @Test
    @DisplayName("mergeTwoLists: [1,2,4] + [1,3,4] -> [1,1,2,3,4,4]")
    void mergeTwoLists_basic() {
        ListNode result = solution.mergeTwoLists(
                ListNode.fromArray(1, 2, 4), ListNode.fromArray(1, 3, 4));
        assertThat(result).isNotNull();
        assertThat(result.toArray()).containsExactly(1, 1, 2, 3, 4, 4);
    }

    @Test
    @DisplayName("mergeTwoLists: empty + empty -> empty")
    void mergeTwoLists_bothEmpty() {
        ListNode result = solution.mergeTwoLists(null, null);
        assertThat(result).isNull();
    }

    @Test
    @DisplayName("mergeTwoLists: empty + [0] -> [0]")
    void mergeTwoLists_oneEmpty() {
        ListNode result = solution.mergeTwoLists(null, ListNode.fromArray(0));
        assertThat(result).isNotNull();
        assertThat(result.toArray()).containsExactly(0);
    }
}