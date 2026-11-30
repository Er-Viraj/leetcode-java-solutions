/**
 * LeetCode 75 - Sort Colors (Medium)
 * Day 18 - Sorting
 *
 * Problem: Given an array nums with n objects coloured red, white
 * or blue, sort them in place so that objects of the same colour
 * are adjacent, with the colours in the order red, white, blue.
 * Use the integers 0, 1 and 2 to represent red, white and blue.
 * You must solve this without using the library's sort function.
 * Example: nums = [2,0,2,1,1,0] -> [0,0,1,1,2,2]
 *
 * Approach: Dutch National Flag — one pass with three pointers.
 * Keep three regions: [0, low) is all 0s, [low, mid) is all 1s,
 * [mid, high] is unknown, and (high, end] is all 2s. Look at
 * nums[mid]: if it is 0, swap it into the 0s region (low) and
 * advance both low and mid — the value swapped in from low is
 * already known to be a 1, so mid can move on. If it is 1, it is
 * already home, so just advance mid. If it is 2, swap it into
 * the 2s region (high) and shrink high — but do not advance mid,
 * because the value swapped in from high is unknown and still
 * needs to be examined. The loop ends when mid passes high and
 * the unknown region is empty.
 *
 * Time: O(n) — one pass, each element is looked at at most twice
 * Space: O(1) — in place, three pointers only
 */
class Solution {
    public void sortColors(int[] nums) {
        int low = 0; // next slot for a 0
        int mid = 0; // current element under examination
        int high = nums.length - 1; // next slot for a 2

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
                // mid stays: the value swapped in from high is unknown
            }
        }
    }

    private void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}
