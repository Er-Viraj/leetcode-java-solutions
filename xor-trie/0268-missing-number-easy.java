// LeetCode 268. Missing Number (Easy)
// Approach: XOR every index 0..n-1, the extra n, and every value in nums.
// Each present number appears twice and cancels, leaving the missing one.
// Time: O(n), Space: O(1)
class Solution {
    public int missingNumber(int[] nums) {
        int missing = nums.length;
        for (int i = 0; i < nums.length; i++) {
            missing ^= i ^ nums[i];
        }
        return missing;
    }
}
