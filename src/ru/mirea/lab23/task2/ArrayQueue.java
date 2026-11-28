package ru.mirea.lab23.task2;

public class ArrayQueue extends AbstractQueue {
    private static final int INITIAL_SIZE = 4;
    private Object[] buffer = new Object[INITIAL_SIZE];
    private int front = 0;

    private void ensureSpace(int needed) {
        if (needed <= buffer.length) {
            return;
        }
        Object[] next = new Object[buffer.length * 2];
        for (int i = 0; i < count; i++) {
            next[i] = buffer[(front + i) % buffer.length];
        }
        buffer = next;
        front = 0;
    }

    @Override
    protected void doEnqueue(Object item) {
        ensureSpace(count + 1);
        int rear = (front + count) % buffer.length;
        buffer[rear] = item;
    }

    @Override
    protected Object doElement() {
        return buffer[front];
    }

    @Override
    protected Object doDequeue() {
        Object res = buffer[front];
        buffer[front] = null;
        front = (front + 1) % buffer.length;
        return res;
    }

    @Override
    protected void doClear() {
        buffer = new Object[INITIAL_SIZE];
        front = 0;
    }
}
