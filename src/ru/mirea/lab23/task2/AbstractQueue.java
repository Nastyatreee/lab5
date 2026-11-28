package ru.mirea.lab23.task2;

public abstract class AbstractQueue implements Queue {
    protected int count = 0;

    @Override
    public void enqueue(Object item) {
        if (item == null) {
            throw new IllegalArgumentException("Элемент не может быть null");
        }
        doEnqueue(item);
        count++;
    }

    @Override
    public Object element() {
        if (count == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return doElement();
    }

    @Override
    public Object dequeue() {
        if (count == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object first = doDequeue();
        count--;
        return first;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public void clear() {
        doClear();
        count = 0;
    }

    protected abstract void doEnqueue(Object item);

    protected abstract Object doElement();

    protected abstract Object doDequeue();

    protected abstract void doClear();
}
