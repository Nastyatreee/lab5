package ru.mirea.lab22;

public class RpnStack {
    private final double[] items;
    private int top;
    private final int maxSize;

    public RpnStack(int maxSize) {
        if (maxSize <= 0) {
            throw new RpnException("Вместимость стека должна быть больше нуля (передано: " + maxSize + ")");
        }
        this.maxSize = maxSize;
        this.items = new double[maxSize];
        this.top = -1;
    }

    public void push(double value) {
        if (isFull()) {
            throw new RpnException("Стек переполнен: максимальный размер " + maxSize);
        }
        items[++top] = value;
    }

    public double pop() {
        if (isEmpty()) {
            throw new RpnException("Невозможно выполнить POP для пустого стека");
        }
        return items[top--];
    }

    public double peek() {
        if (isEmpty()) {
            throw new RpnException("Невозможно выполнить PEEK для пустого стека");
        }
        return items[top];
    }

    public double peek(int position) {
        if (position < 0 || position > top) {
            throw new RpnException("Позиция " + position + " вне диапазона стека [0.." + top + "]");
        }
        return items[position];
    }

    public void change(int position, double newValue) {
        if (position < 0 || position > top) {
            throw new RpnException("Позиция " + position + " вне диапазона стека [0.." + top + "]");
        }
        items[position] = newValue;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == maxSize - 1;
    }

    public int count() {
        return top + 1;
    }

    public int getTopIndex() {
        return top;
    }

    public void reset() {
        top = -1;
    }

    public String display() {
        if (isEmpty()) {
            return "(пусто)";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= top; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(items[i]);
        }
        return sb.toString();
    }
}
