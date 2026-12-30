// LeetCode 132. Palindrome Partitioning II (Hard)
// Approach: Expand around every centre; when s[l..r] is a palindrome, relax
// cuts[r + 1] = min(cuts[r + 1], cuts[l] + 1), where cuts[k] is the minimum
// pieces for the first k characters. Answer is cuts[n] - 1.
// Time: O(n^2), Space: O(n)
class Solution {
    public int minCut(String s) {
        int n = s.length();
        int[] cuts = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            cuts[i] = i;
        }
        for (int center = 0; center < n; center++) {
            expand(s, center, center, cuts);
            expand(s, center, center + 1, cuts);
        }
        return cuts[n] - 1;
    }

    private void expand(String s, int left, int right, int[] cuts) {
        int n = s.length();
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            cuts[right + 1] = Math.min(cuts[right + 1], cuts[left] + 1);
            left--;
            right++;
        }
    }
}
