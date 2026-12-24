// LeetCode 380 — Insert Delete GetRandom O(1) (Medium)
// https://leetcode.com/problems/insert-delete-getrandom-o1/
//
// Approach: Keep the values in an ArrayList (so getRandom is just a
// random index) and a HashMap from value to its index in the list.
// Insert appends. Remove swaps the last element into the removed slot,
// updates that element's index in the map, then drops the last slot —
// no shifting, so every operation is O(1) average.
// Time: O(1) average per operation.
// Space: O(n).

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

class RandomizedSet {
    private final List<Integer> values;
    private final Map<Integer, Integer> indexOf;
    private final Random random;

    public RandomizedSet() {
        values = new ArrayList<>();
        indexOf = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {
        if (indexOf.containsKey(val)) {
            return false;
        }
        indexOf.put(val, values.size());
        values.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer index = indexOf.get(val);
        if (index == null) {
            return false;
        }
        int lastIndex = values.size() - 1;
        int lastValue = values.get(lastIndex);
        values.set(index, lastValue);
        indexOf.put(lastValue, index);
        values.remove(lastIndex);
        indexOf.remove(val);
        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}
