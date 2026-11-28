package ru.mirea.lab23.task1;

public class Main {
    private static void verify(String desc, boolean ok) {
        if (!ok) {
            throw new AssertionError("Провалена проверка: " + desc);
        }
        System.out.println("[PASS] " + desc);
    }

    public static void main(String[] args) {
        System.out.println("--- Проверка ArrayQueueModule ---");
        ArrayQueueModule.clear();
        verify("Пустая очередь при старте", ArrayQueueModule.isEmpty());
        ArrayQueueModule.enqueue("Печать документа 1");
        ArrayQueueModule.enqueue("Печать документа 2");
        ArrayQueueModule.enqueue("Печать документа 3");
        ArrayQueueModule.enqueue("Печать документа 4");
        ArrayQueueModule.enqueue("Печать документа 5");
        verify("Размер равен 5", ArrayQueueModule.size() == 5);
        verify("Начало очереди — документ 1", "Печать документа 1".equals(ArrayQueueModule.element()));
        verify("Извлечен документ 1", "Печать документа 1".equals(ArrayQueueModule.dequeue()));
        verify("Извлечен документ 2", "Печать документа 2".equals(ArrayQueueModule.dequeue()));
        ArrayQueueModule.clear();
        verify("Очистка сбрасывает размер в 0", ArrayQueueModule.isEmpty() && ArrayQueueModule.size() == 0);

        System.out.println("\n--- Проверка ArrayQueueADT ---");
        ArrayQueueADT a = new ArrayQueueADT();
        ArrayQueueADT b = new ArrayQueueADT();
        ArrayQueueADT.enqueue(a, "A1");
        ArrayQueueADT.enqueue(a, "A2");
        ArrayQueueADT.enqueue(b, "B1");
        verify("Очереди A и B изолированы",
                ArrayQueueADT.size(a) == 2 && ArrayQueueADT.size(b) == 1);
        verify("Извлечение из A: A1", "A1".equals(ArrayQueueADT.dequeue(a)));
        verify("Извлечение из B: B1", "B1".equals(ArrayQueueADT.dequeue(b)));
        verify("B теперь пуста, в A остался A2",
                ArrayQueueADT.isEmpty(b) && "A2".equals(ArrayQueueADT.element(a)));

        System.out.println("\n--- Проверка ArrayQueue (кольцевой проход) ---");
        ArrayQueue q = new ArrayQueue();
        for (int cycle = 0; cycle < 4; cycle++) {
            q.enqueue("X" + cycle + "-1");
            q.enqueue("X" + cycle + "-2");
            q.enqueue("X" + cycle + "-3");
            verify("FIFO цикл " + cycle + " (1)", ("X" + cycle + "-1").equals(q.dequeue()));
            verify("FIFO цикл " + cycle + " (2)", ("X" + cycle + "-2").equals(q.dequeue()));
            verify("FIFO цикл " + cycle + " (3)", ("X" + cycle + "-3").equals(q.dequeue()));
        }
        verify("После циклов очередь пуста", q.isEmpty());

        boolean threw = false;
        try {
            q.element();
        } catch (IllegalStateException e) {
            threw = true;
        }
        verify("element() на пустой очереди бросает исключение", threw);
    }
}
