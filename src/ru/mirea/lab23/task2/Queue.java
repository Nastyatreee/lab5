package ru.mirea.lab23.task2;

public interface Queue {
    void enqueue(Object item);
    Object element();
    Object dequeue();
    int size();
    boolean isEmpty();
    void clear();
}
