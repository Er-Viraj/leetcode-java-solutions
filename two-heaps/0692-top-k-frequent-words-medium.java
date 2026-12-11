// LeetCode 692 — Top K Frequent Words (Medium)
// https://leetcode.com/problems/top-k-frequent-words/
//
// Approach: count every word with a HashMap, then keep a min-heap of
// size k of the best words so far. The heap orders by frequency
// ascending, and for equal frequencies by word descending — so the
// heap root is always the weakest of the current top k, and a new
// word only enters if it beats that root. At the end, pop the heap
// into a list and reverse it, giving frequency descending and, for
// ties, alphabetical ascending order.
// Time: O(n log k) — one heap operation per distinct word.
// Space: O(n) — the frequency map; the heap itself is O(k).

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        // Weakest candidate on top: lowest frequency first, and for a
        // tie the alphabetically larger word (so it gets evicted first).
        PriorityQueue<String> minHeap = new PriorityQueue<>((a, b) -> {
            int byFreq = counts.get(a) - counts.get(b);
            return byFreq != 0 ? byFreq : b.compareTo(a);
        });
        for (String word : counts.keySet()) {
            minHeap.offer(word);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        List<String> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll());
        }
        Collections.reverse(result);
        return result;
    }
}
