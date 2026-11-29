/**
 * LeetCode 7 - Reverse Integer (Medium)
 * Day 17 - Math
 *
 * Problem: Given a signed 32-bit integer x, return x with its
 * digits reversed. If reversing x causes the value to go outside
 * the signed 32-bit range [-2^31, 2^31 - 1], return 0.
 * Example: x = 123 -> 321
 *          x = -123 -> -321
 *          x = 120 -> 21
 *          x = 1534236469 -> 0 (reversal would overflow)
 *
 * Assume the environment does not allow you to store 64-bit
 * integers.
 *
 * Approach: Peel digits off x with % 10 and build the answer one
 * digit at a time. The trap is overflow: checking after doing
 * reversed * 10 + digit is already too late, because the multiply
 * itself would have wrapped. So check BEFORE each push: if
 * reversed is already past MAX_VALUE / 10, one more digit must
 * overflow; if it is exactly MAX_VALUE / 10, only a digit up to 7
 * still fits (Integer.MAX_VALUE ends in 7). Mirror the check for
 * negatives with MIN_VALUE / 10 and the digit -8. Java's % keeps
 * the sign of x, so negative digits work with the same loop.
 *
 * Time: O(log10(|x|)) — one step per digit
 * Space: O(1) — two variables
 */
class Solution {
    public int reverse(int x) {
        int reversed = 0;
        while (x != 0) {
            int digit = x % 10;
            x /= 10;

            // Overflow check BEFORE multiplying: the multiply itself
            // would wrap, so the check after it would be useless.
            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if (reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            reversed = reversed * 10 + digit;
        }
        return reversed;
    }
}
