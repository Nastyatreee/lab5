package ru.mirea.lab23.task1;

public class ArrayQueueModule {
    private static final int DEFAULT_CAP = 4;
    private static Object[] buffer = new Object[DEFAULT_CAP];
    private static int front = 0;
    private static int count = 0;

    private ArrayQueueModule() {
    }

    private static void growIfNeeded(int minCap) {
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

    public static void enqueue(Object item) {
        if (item == null) {
            throw new IllegalArgumentException("Запрещено добавлять null в очередь");
        }
        growIfNeeded(count + 1);
        int rear = (front + count) % buffer.length;
        buffer[rear] = item;
        count++;
    }

    public static Object element() {
        if (count == 0) {
            throw new IllegalStateException("Невозможно прочитать элемент: очередь пуста");
        }
        return buffer[front];
    }

    public static Object dequeue() {
        if (count == 0) {
            throw new IllegalStateException("Невозможно удалить элемент: очередь пуста");
        }
        Object first = buffer[front];
        buffer[front] = null;
        front = (front + 1) % buffer.length;
        count--;
        return first;
    }

    public static int size() {
        return count;
    }

    public static boolean isEmpty() {
        return count == 0;
    }

    public static void clear() {
        buffer = new Object[DEFAULT_CAP];
        front = 0;
        count = 0;
    }
}
