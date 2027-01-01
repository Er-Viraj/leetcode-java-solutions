// LeetCode 274. H-Index (Medium)
// Approach: Counting sort. The h-index can never exceed n, so bucket papers
// by citation count capped at n. Sweep from the top bucket down, keeping a
// running total of papers with at least that many citations; the first
// bucket where the total reaches the bucket index is the h-index.
// Time: O(n), Space: O(n)
class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];
        for (int c : citations) {
            buckets[Math.min(c, n)]++;
        }

        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += buckets[h];
            if (papers >= h) {
                return h;
            }
        }
        return 0;
    }
}
