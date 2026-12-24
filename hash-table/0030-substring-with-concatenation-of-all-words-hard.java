// LeetCode 30 — Substring with Concatenation of All Words (Hard)
// https://leetcode.com/problems/substring-with-concatenation-of-all-words/
//
// Approach: All words have the same length L, so a valid substring is a
// run of words.size() consecutive L-sized chunks whose multiset equals
// the words multiset. Slide a window of chunks separately for each
// offset 0..L-1 (chunk boundaries depend on the offset). A HashMap of
// needed counts plus a running count of matched chunks tells us when
// the window holds exactly the right words; a chunk that is not a word
// at all resets the window.
// Time: O(n * L) worst case for substring hashing, O(n) chunks scanned.
// Space: O(number of distinct words).

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> answer = new ArrayList<>();
        int wordLength = words[0].length();
        int wordCount = words.length;
        int totalLength = wordLength * wordCount;
        if (s.length() < totalLength) {
            return answer;
        }

        Map<String, Integer> needed = new HashMap<>();
        for (String word : words) {
            needed.merge(word, 1, Integer::sum);
        }

        for (int offset = 0; offset < wordLength; offset++) {
            Map<String, Integer> window = new HashMap<>();
            int matched = 0;
            int left = offset;
            for (int right = offset; right + wordLength <= s.length(); right += wordLength) {
                String chunk = s.substring(right, right + wordLength);
                if (!needed.containsKey(chunk)) {
                    window.clear();
                    matched = 0;
                    left = right + wordLength;
                    continue;
                }
                window.merge(chunk, 1, Integer::sum);
                matched++;
                while (window.get(chunk) > needed.get(chunk)) {
                    String leftChunk = s.substring(left, left + wordLength);
                    window.merge(leftChunk, -1, Integer::sum);
                    matched--;
                    left += wordLength;
                }
                if (matched == wordCount) {
                    answer.add(left);
                    String leftChunk = s.substring(left, left + wordLength);
                    window.merge(leftChunk, -1, Integer::sum);
                    matched--;
                    left += wordLength;
                }
            }
        }
        return answer;
    }
}
