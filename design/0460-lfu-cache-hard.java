/**
 * LeetCode 460 - LFU Cache (Hard)
 * Day 20 - Design
 *
 * Problem: Design a Least Frequently Used cache with a fixed
 * capacity. get(key) returns the value or -1 if absent; put(key,
 * value) inserts or updates. When a new key goes into a full cache,
 * evict the least frequently used key; on a frequency tie, evict
 * the least recently used of those. Every get and every put counts
 * as one use of the key. Both operations must run in O(1) average.
 * Example: capacity 2; put(1, 1), put(2, 2), get(1) -> 1,
 * put(3, 3) evicts key 2, get(2) -> -1, get(3) -> 3,
 * put(4, 4) evicts key 1, get(1) -> -1, get(3) -> 3, get(4) -> 4
 *
 * Approach: The LRU trick (one map + one ordered list) is not
 * enough, because eviction here is two-level: lowest frequency
 * first, then least recent within that frequency. So group keys
 * into buckets by frequency: a map from count to a LinkedHashSet
 * of keys, where the set keeps insertion order and so hands out
 * the least recently used key of that count first. A promotion
 * moves a key from bucket f to bucket f + 1 — two O(1) steps.
 * The last piece is knowing which bucket to evict from without
 * scanning: keep minFreq, the smallest frequency present. It only
 * ever changes in two ways — a fresh key always starts at count 1,
 * so an insert resets it to 1, and a promotion that empties the
 * minFreq bucket moves it up by exactly one, because the promoted
 * key now sits at minFreq + 1. Eviction is then "pop the oldest
 * key from buckets[minFreq]".
 *
 * Time: O(1) average per operation | Space: O(capacity)
 */
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

class LFUCache {
    private final int capacity;
    private int minFreq = 0;
    private final Map<Integer, Integer> values = new HashMap<>();
    private final Map<Integer, Integer> counts = new HashMap<>();
    // Frequency -> keys at that frequency, in recency order
    // (oldest first, so the eviction candidate is the first element).
    private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!values.containsKey(key)) {
            return -1;
        }
        touch(key);
        return values.get(key);
    }

    public void put(int key, int value) {
        if (capacity <= 0) {
            return;
        }
        if (values.containsKey(key)) {
            values.put(key, value);
            touch(key);
            return;
        }
        if (values.size() == capacity) {
            // Evict the least recently used key of the lowest frequency.
            LinkedHashSet<Integer> lowest = buckets.get(minFreq);
            int victim = lowest.iterator().next();
            lowest.remove(victim);
            values.remove(victim);
            counts.remove(victim);
        }
        values.put(key, value);
        counts.put(key, 1);
        buckets.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        minFreq = 1;
    }

    // One use of a key: move it from bucket f to bucket f + 1.
    private void touch(int key) {
        int freq = counts.get(key);
        LinkedHashSet<Integer> bucket = buckets.get(freq);
        bucket.remove(key);
        if (freq == minFreq && bucket.isEmpty()) {
            // The promoted key now sits at minFreq + 1, so the
            // minimum can only rise by exactly one step.
            minFreq++;
        }
        counts.put(key, freq + 1);
        buckets.computeIfAbsent(freq + 1, k -> new LinkedHashSet<>()).add(key);
    }
}
