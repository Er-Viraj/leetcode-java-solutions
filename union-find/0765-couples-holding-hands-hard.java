/**
 * LeetCode 765 - Couples Holding Hands (Hard)
 * Day 21 - Union Find
 *
 * Problem: n couples sit in 2n seats in a row; row[i] is the
 * person in seat i. Couple k is persons (2k, 2k + 1). Return the
 * minimum number of swaps of any two people so that every couple
 * sits side by side.
 * Example: row = [0,2,1,3] -> 1 (swap seats 1 and 2).
 *
 * Approach: Look at the row seat-pair by seat-pair. The two
 * people in a pair belong to two couples; union those two couple
 * numbers. After one pass, each Union-Find component is a group
 * of couples tangled together in a cycle: a component of k
 * couples needs exactly k - 1 swaps to seat them all correctly
 * (each swap fixes one couple, the last couple falls into place
 * for free). Summed over all components the answer is
 * n - (number of components). Counting roots gives the component
 * count directly. Path compression keeps each find almost O(1).
 *
 * Time: O(n * a(n)) | Space: O(n) for the parent array
 */
class Solution {
    private int[] parent;

    public int minSwapsCouples(int[] row) {
        int n = row.length / 2;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < row.length; i += 2) {
            union(row[i] / 2, row[i + 1] / 2);
        }
        int components = 0;
        for (int i = 0; i < n; i++) {
            if (find(i) == i) {
                components++;
            }
        }
        return n - components;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
