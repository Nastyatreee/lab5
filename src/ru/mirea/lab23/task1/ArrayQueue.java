package ru.mirea.lab23.task1;

public class ArrayQueue {
    private static final int DEFAULT_CAP = 4;
    private Object[] buffer = new Object[DEFAULT_CAP];
    private int front = 0;
    private int count = 0;

    private void growIfNeeded(int minCap) {
        if (minCap <= buffer.length) {
            return;
        }
        Object[] enlarged = new Object[buffer.length * 2];
        for (int i = 0; i < count; i++) {
            enlarged[i] = buffer[(front + i) % buffer.length];
        }
        buffer = enlarged;
        front = 0;
    }

    public void enqueue(Object item) {
        if (item == null) {
            throw new IllegalArgumentException("Запрещено добавлять null в очередь");
        }
        growIfNeeded(count + 1);
        int rear = (front + count) % buffer.length;
        buffer[rear] = item;
        count++;
    }

    public Object element() {
        if (count == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return buffer[front];
    }

    public Object dequeue() {
        if (count == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object first = buffer[front];
        buffer[front] = null;
        front = (front + 1) % buffer.length;
        count--;
        return first;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void clear() {
        buffer = new Object[DEFAULT_CAP];
        front = 0;
        count = 0;
    }
}
