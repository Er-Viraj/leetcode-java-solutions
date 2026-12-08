// LeetCode 127 — Word Ladder (Hard)
// https://leetcode.com/problems/word-ladder/
//
// Approach: breadth-first search over words. Each word is a node; two words
// are adjacent if they differ in exactly one letter, and BFS on this
// unweighted graph finds the shortest transformation. Comparing every pair
// of words would be O(N^2 * L), so instead generate neighbours on the fly:
// for each word, try all 26 letters at each position and keep only the ones
// present in the word set. A HashSet holds the words not yet visited, so
// each word is processed once. The queue stores (word, steps); when we
// generate endWord we return steps + 1.
// Time: O(N * L * 26) — N words, each generating 26 * L candidates.
// Space: O(N * L) — the word set and the queue.

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) {
            return 0;
        }
        if (beginWord.equals(endWord)) {
            return 1;
        }
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        words.remove(beginWord);
        int steps = 1;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                String word = queue.poll();
                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) {
                            continue;
                        }
                        chars[pos] = c;
                        String next = new String(chars);
                        if (next.equals(endWord)) {
                            return steps + 1;
                        }
                        if (words.contains(next)) {
                            words.remove(next);
                            queue.offer(next);
                        }
                    }
                    chars[pos] = original;
                }
            }
            steps++;
        }
        return 0;
    }
}
