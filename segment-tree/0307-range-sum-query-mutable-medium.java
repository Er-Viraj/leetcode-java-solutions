// LeetCode 307 — Range Sum Query - Mutable (Medium)
// https://leetcode.com/problems/range-sum-query-mutable/
//
// Approach: Fenwick tree (binary indexed tree). Prefix sums break once
// values can change, so instead each tree slot stores the sum of a
// power-of-two sized block ending at its index. Adding a delta walks
// upward with i += i & -i, and a prefix sum walks downward with
// i -= i & -i; both touch O(log n) blocks. update() pushes only the
// difference between the new and old value. A range sum is the
// difference of two prefix sums.
// Time: O(n log n) to build, O(log n) per update and per query.
// Space: O(n) for the tree and the current values.

class NumArray {
    private final int[] bit;
    private final int[] nums;
    private final int n;

    public NumArray(int[] nums) {
        this.nums = nums.clone();
        this.n = nums.length;
        this.bit = new int[n + 1];
        for (int i = 0; i < n; i++) {
            add(i, nums[i]);
        }
    }

    public void update(int index, int val) {
        add(index, val - nums[index]);
        nums[index] = val;
    }

    public int sumRange(int left, int right) {
        return prefixSum(right) - prefixSum(left - 1);
    }

    private void add(int index, int delta) {
        for (int i = index + 1; i <= n; i += i & -i) {
            bit[i] += delta;
        }
    }

    private int prefixSum(int index) {
        int sum = 0;
        for (int i = index + 1; i > 0; i -= i & -i) {
            sum += bit[i];
        }
        return sum;
    }
}
