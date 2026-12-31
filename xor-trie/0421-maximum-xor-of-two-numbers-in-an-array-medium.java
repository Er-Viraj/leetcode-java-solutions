// LeetCode 421. Maximum XOR of Two Numbers in an Array (Medium)
// Approach: Binary trie of all numbers, bits 30 down to 0. For each number,
// walk the trie preferring the opposite bit at every level, which sets that
// XOR bit to 1 whenever any stored number allows it.
// Time: O(31 * n), Space: O(31 * n)
class Solution {
    private static class Node {
        Node[] child = new Node[2];
    }

    public int findMaximumXOR(int[] nums) {
        Node root = new Node();
        for (int num : nums) {
            Node node = root;
            for (int bit = 30; bit >= 0; bit--) {
                int b = (num >> bit) & 1;
                if (node.child[b] == null) {
                    node.child[b] = new Node();
                }
                node = node.child[b];
            }
        }
        int best = 0;
        for (int num : nums) {
            Node node = root;
            int cur = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int b = (num >> bit) & 1;
                if (node.child[b ^ 1] != null) {
                    cur |= (1 << bit);
                    node = node.child[b ^ 1];
                } else {
                    node = node.child[b];
                }
            }
            best = Math.max(best, cur);
        }
        return best;
    }
}
