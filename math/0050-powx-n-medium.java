/**
 * LeetCode 50 - Pow(x, n) (Medium)
 * Day 17 - Math
 *
 * Problem: Implement pow(x, n), which calculates x raised to the
 * power n (i.e. x^n). Do not use the built-in power function.
 * Example: x = 2.00000, n = 10 -> 1024.00000
 *          x = 2.10000, n = 3 -> 9.26100
 *          x = 2.00000, n = -2 -> 0.25000
 *
 * Constraints: -100.0 < x < 100.0, -2^31 <= n <= 2^31 - 1.
 *
 * Approach: Binary exponentiation (fast power). Multiplying x by
 * itself n times is O(n), and n can be about 2 billion. Instead,
 * read n in binary: every squaring doubles the exponent, so
 * x^10 = x^8 * x^2, because 10 in binary is 1010. Walk the bits
 * from the lowest: keep squaring the base, and whenever the
 * current bit is 1, multiply the current base into the result.
 * That is only O(log n) multiplications.
 * A negative exponent is a reciprocal: x^-n = (1/x)^n. The
 * exponent is held in a long, because -Integer.MIN_VALUE does
 * not fit in an int (negating -2^31 overflows), which is the
 * hidden trap in this problem.
 *
 * Time: O(log |n|) — one step per bit of the exponent
 * Space: O(1) — iterative, no recursion stack
 */
class Solution {
    public double myPow(double x, int n) {
        // long, because -Integer.MIN_VALUE (2^31) overflows an int.
        long exp = n;
        if (exp < 0) {
            x = 1 / x;
            exp = -exp;
        }

        double result = 1.0;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result *= x; // this bit is set: include current power
            }
            x *= x; // square the base: exponent doubles
            exp >>= 1;
        }
        return result;
    }
}
