// LeetCode 241 — Different Ways to Add Parentheses (Medium)
// https://leetcode.com/problems/different-ways-to-add-parentheses/
//
// Approach: divide and conquer on every operator. Each operator in the
// expression can be the last one evaluated, so split the expression at
// that operator, recursively compute every result of the left and right
// parts, and combine each pair with the operator. A part with no
// operator is a single number. Results are memoised by substring so
// repeated sub-expressions are computed once.
// Time: O(Catalan(n)) results for n operators — every parenthesisation
// is a distinct answer, so this is output-bound.
// Space: O(Catalan(n)) for the memoised result lists.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    private final Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> cached = memo.get(expression);
        if (cached != null) {
            return cached;
        }

        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));
                for (int a : left) {
                    for (int b : right) {
                        if (c == '+') {
                            results.add(a + b);
                        } else if (c == '-') {
                            results.add(a - b);
                        } else {
                            results.add(a * b);
                        }
                    }
                }
            }
        }

        if (results.isEmpty()) {
            results.add(Integer.parseInt(expression));
        }
        memo.put(expression, results);
        return results;
    }
}
