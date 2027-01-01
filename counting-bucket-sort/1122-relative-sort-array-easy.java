// LeetCode 1122. Relative Sort Array (Easy)
// Approach: Counting sort. Values are bounded by 1000, so count frequencies
// of arr1 in a fixed array. First emit each value of arr2 in order, as many
// times as it occurs; then sweep the count array from 0 upward to emit the
// remaining values in ascending order.
// Time: O(n + m + K) where K = 1001, Space: O(K)
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];
        for (int x : arr1) {
            count[x]++;
        }

        int[] result = new int[arr1.length];
        int idx = 0;
        for (int x : arr2) {
            while (count[x] > 0) {
                result[idx++] = x;
                count[x]--;
            }
        }
        for (int x = 0; x < count.length; x++) {
            while (count[x] > 0) {
                result[idx++] = x;
                count[x]--;
            }
        }
        return result;
    }
}
