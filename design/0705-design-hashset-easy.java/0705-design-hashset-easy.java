/**
 * LeetCode 705 - Design HashSet (Easy)
 * Day 20 - Design
 *
 * Problem: Design a HashSet without using any built-in hash table
 * libraries. Implement MyHashSet with add(key), remove(key) and
 * contains(key). Keys are integers in the range 0 <= key <= 10^6,
 * and at most 10^4 calls are made in total.
 * Example: add(1), add(2), contains(1) -> true, contains(3) -> false,
 * add(2), contains(2) -> true, remove(2), contains(2) -> false
 *
 * Approach: The keys live in a small, fixed range, so there is no
 * need for hashing at all — the key itself is the index. Keep a
 * boolean array of size 10^6 + 1 where slot i records whether key i
 * is present. add sets the slot, remove clears it, contains reads it.
 * This is direct addressing: no collisions, no buckets, and every
 * operation is a single array access. (For unbounded keys the same
 * interface would need real buckets with chaining, but the bounded
 * range here makes the array the honest, optimal answer.)
 *
 * Time: O(1) per operation | Space: O(10^6) for the presence array
 */
class MyHashSet {
    // One slot per possible key: 0 .. 1,000,000.
    private final boolean[] present = new boolean[1_000_001];

    public MyHashSet() {
    }

    public void add(int key) {
        present[key] = true;
    }

    public void remove(int key) {
        present[key] = false;
    }

    public boolean contains(int key) {
        return present[key];
    }
}
