package com.reftch.leetcode;

import com.reftch.leetcode.solutions.S0001_TwoSum;
import com.reftch.leetcode.solutions.S0009_PalindromeNumber;
import com.reftch.leetcode.solutions.S0020_ValidParentheses;

import java.util.Arrays;

/**
 * Demo runner for running solution classes from the command line.
 *
 * Usage:
 *   mvn clean compile
 *   java -cp target/classes com.reftch.leetcode.Main
 *
 * Note: only includes solutions that are implemented. Unimplemented
 * solutions (throwing UnsupportedOperationException) are skipped.
 */
public final class Main {

    public static void main(String[] args) {
        // S0001. Two Sum
        var twoSum = new S0001_TwoSum();
        System.out.println("Two Sum [2,7,11,15], target=9: " + Arrays.toString(twoSum.twoSum(new int[] {2, 7, 11, 15}, 9)));

        // S0009. Palindrome Number
        var palindrome = new S0009_PalindromeNumber();
        System.out.println("Palindrome 121: " + palindrome.isPalindrome(121));
        System.out.println("Palindrome 123: " + palindrome.isPalindrome(123));

        // S0020. Valid Parentheses
        var valid = new S0020_ValidParentheses();
        System.out.println("Valid Parentheses \"()[]{}\": " + valid.isValid("()[]{}"));
        System.out.println("Valid Parentheses \"(]\": " + valid.isValid("(]"));
    }
}