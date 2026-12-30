package com.reftch.leetcode.solutions;

/**
 * LeetCode 0014. Longest Common Prefix.
 *
 * Write a function to find the longest common prefix string
 * amongst an array of strings. If there is none, return an
 * empty string "".
 *
 * Example:
 * Input: strs = ["flower","flow","flight"] -> Output: "fl"
 * Input: strs = ["dog","racecar","car"] -> Output: ""
 */
public final class S0014_LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
       if (strs == null || strs.length == 0) {
            return "";
        }

        // Start with the first string as the common prefix
        String prefix = strs[0];
        
        // Compare other strings
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
 
        return prefix;
    }
}