package ru.mirea.lab23.task2;

public class LinkedQueue extends AbstractQueue {
    private static final class LinkNode {
        final Object data;
        LinkNode next;

        LinkNode(Object data) {
            this.data = data;
        }
    }

    private LinkNode first;
    private LinkNode last;

    @Override
    protected void doEnqueue(Object item) {
        LinkNode node = new LinkNode(item);
        if (last == null) {
            first = node;
            last = node;
        } else {
            last.next = node;
            last = node;
        }
    }

    @Override
    protected Object doElement() {
        return first.data;
    }

    @Override
    protected Object doDequeue() {
        Object value = first.data;
        first = first.next;
        if (first == null) {
            last = null;
        }
        return value;
    }

    @Override
    protected void doClear() {
        first = null;
        last = null;
    }
}
