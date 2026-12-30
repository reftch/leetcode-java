package com.reftch.leetcode.model;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Singly-linked list node shared by linked-list problems (e.g. LeetCode 0021).
 * Mirrors the {@code ListNode} provided by the LeetCode harness.
 */
public class ListNode {

    public int val;
    public ListNode next;

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /**
     * Builds a list from values, e.g. {@code ListNode.fromArray(1, 2, 3)}.
     * Returns {@code null} for an empty input.
     */
    public static ListNode fromArray(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        return head;
    }

    /**
     * Collects the list values into an array (useful in tests).
     */
    public int[] toArray() {
        var values = new ArrayList<Integer>();
        for (var node = this; node != null; node = node.next) {
            values.add(node.val);
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    @Override
    public String toString() {
        return Arrays.toString(toArray());
    }
}