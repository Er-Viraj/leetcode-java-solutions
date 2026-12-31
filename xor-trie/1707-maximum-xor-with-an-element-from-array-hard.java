// LeetCode 1707. Maximum XOR With an Element From Array (Hard)
// Approach: Sort nums and answer queries in increasing m, inserting every
// nums value <= m into a binary trie as we go. Each query then greedily
// prefers the opposite bit in the trie; an empty trie means answer -1.
// Time: O((n + q) log n + 31 * (n + q)), Space: O(31 * n + q)
import java.util.Arrays;

class Solution {
    private static class Node {
        Node[] child = new Node[2];
    }

    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        int q = queries.length;
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a][1], queries[b][1]));

        int[] ans = new int[q];
        Node root = new Node();
        int p = 0;
        for (int idx : order) {
            int x = queries[idx][0];
            int m = queries[idx][1];
            while (p < nums.length && nums[p] <= m) {
                Node node = root;
                for (int bit = 30; bit >= 0; bit--) {
                    int b = (nums[p] >> bit) & 1;
                    if (node.child[b] == null) {
                        node.child[b] = new Node();
                    }
                    node = node.child[b];
                }
                p++;
            }
            if (p == 0) {
                ans[idx] = -1;
                continue;
            }
            Node node = root;
            int cur = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int b = (x >> bit) & 1;
                if (node.child[b ^ 1] != null) {
                    cur |= (1 << bit);
                    node = node.child[b ^ 1];
                } else {
                    node = node.child[b];
                }
            }
            ans[idx] = cur;
        }
        return ans;
    }
}
