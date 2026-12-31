// LeetCode 2429. Minimize XOR (Medium)
// Approach: x must have as many set bits as num2. First copy num1's set bits
// from high to low, so those XOR bits become 0; if set bits still remain,
// place them in the lowest zero positions to keep the XOR small.
// Time: O(31), Space: O(1)
class Solution {
    public int minimizeXor(int num1, int num2) {
        int need = Integer.bitCount(num2);
        int x = 0;
        for (int bit = 30; bit >= 0 && need > 0; bit--) {
            if (((num1 >> bit) & 1) == 1) {
                x |= (1 << bit);
                need--;
            }
        }
        for (int bit = 0; bit <= 30 && need > 0; bit++) {
            if (((x >> bit) & 1) == 0) {
                x |= (1 << bit);
                need--;
            }
        }
        return x;
    }
}
