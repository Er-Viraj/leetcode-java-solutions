// LeetCode 118 — Pascal's Triangle (Easy)
// https://leetcode.com/problems/pascals-triangle/
//
// Approach: Build the triangle row by row. Row i has i + 1 entries, the
// two ends are always 1, and every interior entry is the sum of the two
// entries above it in the previous row (Pascal's rule, which is also the
// binomial identity C(n, k) = C(n - 1, k - 1) + C(n - 1, k)).
// Time: O(numRows^2) — the output itself has that many entries.
// Space: O(numRows^2) for the returned triangle.

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    List<Integer> prev = triangle.get(i - 1);
                    row.add(prev.get(j - 1) + prev.get(j));
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
}
