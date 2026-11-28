package ru.mirea.lab23.task2;

public class Main {
    private static void runSuite(String name, Queue queue) {
        System.out.println("Тестирование " + name + ":");
        for (int i = 0; i < 10; i++) {
            queue.enqueue(i * 10);
        }
        if (queue.size() != 10 || !Integer.valueOf(0).equals(queue.element())) {
            throw new AssertionError(name + ": неверный размер или голова очереди");
        }
        for (int i = 0; i < 6; i++) {
            Object val = queue.dequeue();
            if (!Integer.valueOf(i * 10).equals(val)) {
                throw new AssertionError(name + ": нарушен порядок FIFO на шаге " + i);
            }
        }
        if (queue.size() != 4 || !Integer.valueOf(60).equals(queue.element())) {
            throw new AssertionError(name + ": неверный остаток после удаления");
        }
        queue.clear();
        if (!queue.isEmpty()) {
            throw new AssertionError(name + ": очередь должна быть пуста после clear()");
        }
        queue.enqueue("Финальный");
        if (!"Финальный".equals(queue.dequeue())) {
            throw new AssertionError(name + ": ошибка повторного использования после clear()");
        }
        System.out.println("  [OK] Все проверки для " + name + " пройдены.");
    }

    public static void main(String[] args) {
        runSuite("ArrayQueue", new ArrayQueue());
        runSuite("LinkedQueue", new LinkedQueue());
    }
}
