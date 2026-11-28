package ru.mirea.lab23.task1;

public class ArrayQueueADT {
    private static final int DEFAULT_CAP = 4;
    private Object[] buffer = new Object[DEFAULT_CAP];
    private int front = 0;
    private int count = 0;

    private static void requireQueue(ArrayQueueADT q) {
        if (q == null) {
            throw new IllegalArgumentException("Передана пустая ссылка на очередь (null)");
        }
    }

    private static void growIfNeeded(ArrayQueueADT q, int minCap) {
        if (minCap <= q.buffer.length) {
            return;
        }
        Object[] enlarged = new Object[q.buffer.length * 2];
        for (int i = 0; i < q.count; i++) {
            enlarged[i] = q.buffer[(q.front + i) % q.buffer.length];
        }
        q.buffer = enlarged;
        q.front = 0;
    }


    public static void enqueue(ArrayQueueADT q, Object item) {
        requireQueue(q);
        if (item == null) {
            throw new IllegalArgumentException("Запрещено добавлять null в очередь");
        }
        growIfNeeded(q, q.count + 1);
        int rear = (q.front + q.count) % q.buffer.length;
        q.buffer[rear] = item;
        q.count++;
    }


    public static Object element(ArrayQueueADT q) {
        requireQueue(q);
        if (q.count == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return q.buffer[q.front];
    }


    public static Object dequeue(ArrayQueueADT q) {
        requireQueue(q);
        if (q.count == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object first = q.buffer[q.front];
        q.buffer[q.front] = null;
        q.front = (q.front + 1) % q.buffer.length;
        q.count--;
        return first;
    }


    public static int size(ArrayQueueADT q) {
        requireQueue(q);
        return q.count;
    }


    public static boolean isEmpty(ArrayQueueADT q) {
        requireQueue(q);
        return q.count == 0;
    }


    public static void clear(ArrayQueueADT q) {
        requireQueue(q);
        q.buffer = new Object[DEFAULT_CAP];
        q.front = 0;
        q.count = 0;
    }
}
