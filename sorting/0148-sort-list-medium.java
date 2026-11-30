/**
 * LeetCode 148 - Sort List (Medium)
 * Day 18 - Sorting
 *
 * Problem: Given the head of a linked list, return the list after
 * sorting it in ascending order.
 * Example: head = [4,2,1,3] -> [1,2,3,4]
 * Constraints: the number of nodes is in [0, 5 * 10^4], and the
 * follow-up asks for O(n log n) time and O(1) space.
 *
 * Approach: Top-down merge sort, the classic sort for linked
 * lists. An array sort would need random access, but a list can
 * be split and merged by rewiring pointers. Split the list into
 * two halves with slow/fast pointers (fast moves two steps, slow
 * moves one; when fast reaches the end, slow is at the middle),
 * cut the list at slow, sort each half recursively, then merge
 * the two sorted halves with a dummy head, always taking the
 * smaller front node. The recursion depth is O(log n), so the
 * extra space is O(log n) from the call stack — the merge itself
 * allocates no new nodes. A bottom-up merge sort would get O(1)
 * space, but the top-down version is the clearer one to revise
 * from. Base case: a list of 0 or 1 nodes is already sorted.
 *
 * Time: O(n log n) — log n levels, each level merges n nodes
 * Space: O(log n) — recursion depth (merge itself is O(1))
 */
class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head; // 0 or 1 node: already sorted
        }

        // Split: slow lands on the middle, prev is the node before it.
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = null; // cut the list into two halves

        ListNode left = sortList(head);
        ListNode right = sortList(slow);
        return merge(left, right);
    }

    // Merges two sorted lists by rewiring pointers, no new nodes.
    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
