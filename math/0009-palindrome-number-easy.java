/**
 * LeetCode 9 - Palindrome Number (Easy)
 * Day 17 - Math
 *
 * Problem: Given an integer x, return true if x is a palindrome,
 * and false otherwise.
 * Example: x = 121 -> true
 *          x = -121 -> false
 *          x = 10 -> false
 *
 * Follow-up: Could you solve it without converting the integer
 * to a string?
 *
 * Approach: Reverse only the second half of the number. Negatives
 * are never palindromes (the minus sign has no mirror), and a
 * non-zero number ending in 0 cannot be one either (a palindrome
 * ending in 0 would have to start with 0). Peel digits off x into
 * a growing reversed half until the two halves meet in the middle.
 * If the length is even the halves are equal; if odd, the middle
 * digit sits in the reversed half, so drop it with / 10. Reversing
 * only half also means the reversed part can never overflow a
 * 32-bit int, which is the trap in reversing the whole number.
 *
 * Time: O(log10(x)) — one step per digit, halved
 * Space: O(1) — two variables
 */
class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers, and non-zero numbers ending in 0, are
        // never palindromes (0 itself is one).
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversed = 0;
        while (x > reversed) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }

        // Even length: halves equal. Odd length: reversed holds the
        // extra middle digit, so drop it before comparing.
        return x == reversed || x == reversed / 10;
    }
}
