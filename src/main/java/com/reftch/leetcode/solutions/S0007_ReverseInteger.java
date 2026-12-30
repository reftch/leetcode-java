package com.reftch.leetcode.solutions;

/**
 * LeetCode 0007. Reverse Integer.
 *
 * Given a signed 32-bit integer x, return x with its digits reversed.
 * If reversing x causes the value to go outside the signed 32-bit
 * integer range [-2^31, 2^31 - 1], return 0 (LeetCode convention).
 *
 * Example:
 * Input: x = 123        -> Output: 321
 * Input: x = -120       -> Output: -21
 * Input: x = 1534236469 -> Output: 0 (overflow)
 */
public final class S0007_ReverseInteger {

    public int reverse(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10;
            x /= 10;

            if (wouldOverflow(result, digit)) {
                return 0;
            }
            result = result * 10 + digit;
        }

        return result;
    }

    private boolean wouldOverflow(int result, int digit) {
        int maxPrefix = Integer.MAX_VALUE / 10;
        int minPrefix = Integer.MIN_VALUE / 10;

        return (
            result > maxPrefix ||
            (result == maxPrefix && digit > 7) ||
            result < minPrefix ||
            (result == minPrefix && digit < -8)
        );
    }
}
