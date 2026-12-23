// LeetCode 622 — Design Circular Queue (Medium)
// https://leetcode.com/problems/design-circular-queue/
//
// Approach: Fixed array used as a ring. We track the head index and how
// many elements are stored; the tail slot is derived as
// (head + size) % capacity and the rear element sits at
// (head + size - 1) % capacity. Keeping an explicit size is what lets us
// tell a full queue from an empty one, since head alone cannot.
// Time: O(1) for every operation.
// Space: O(k) for the backing array.

class MyCircularQueue {
    private final int[] data;
    private final int capacity;
    private int head;
    private int size;

    public MyCircularQueue(int k) {
        data = new int[k];
        capacity = k;
        head = 0;
        size = 0;
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        data[(head + size) % capacity] = value;
        size++;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        head = (head + 1) % capacity;
        size--;
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : data[head];
    }

    public int Rear() {
        return isEmpty() ? -1 : data[(head + size - 1) % capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}
