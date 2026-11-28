package ru.mirea.lab24.task2;

public class FunctionalChair implements Chair {
    public int sum(int a, int b) {
        return a + b;
    }

    @Override
    public String getName() {
        return "Многофункциональный стул";
    }
}
