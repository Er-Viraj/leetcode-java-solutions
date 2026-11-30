/**
 * LeetCode 23 - Merge k Sorted Lists (Hard)
 * Day 18 - Sorting
 *
 * Problem: You are given an array of k linked lists, each sorted
 * in ascending order. Merge all the lists into one sorted linked
 * list and return it.
 * Example: lists = [[1,4,5],[1,3,4],[2,6]] -> [1,1,2,3,4,4,5,6]
 * Constraints: k <= 10^4, each list has at most 500 nodes, and
 * the total number of nodes is at most 10^4.
 *
 * Approach: Min-heap of the k current heads. At any moment the
 * smallest not-yet-placed node must be one of the k list heads,
 * because every list is sorted. So push the head of each
 * non-empty list into a min-heap ordered by node value, then
 * repeatedly pop the smallest node, append it to the answer,
 * and push its next node in — the heap always holds exactly
 * one node per list that still has nodes left. This beats
 * merging the lists one pair at a time (k passes over the data)
 * and beats collecting every value, sorting, and rebuilding
 * (O(N log N) with extra space), because each node enters and
 * leaves the heap once, and the heap never holds more than k
 * nodes. Skip empty lists when seeding the heap.
 *
 * Time: O(N log k) — N nodes, each heap push/pop costs log k
 * Space: O(k) — the heap holds at most one node per list
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        // Min-heap by node value: the smallest head is always on top.
        PriorityQueue<ListNode> heap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.val, b.val));

        for (ListNode list : lists) {
            if (list != null) {
                heap.offer(list);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (!heap.isEmpty()) {
            ListNode smallest = heap.poll();
            tail.next = smallest;
            tail = tail.next;
            if (smallest.next != null) {
                heap.offer(smallest.next);
            }
        }
        return dummy.next;
    }
}
