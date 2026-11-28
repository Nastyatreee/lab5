package ru.mirea.lab24.task2;

public class Client {
    public Chair chair;

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    public void sit() {
        if (chair == null) {
            System.out.println("Стул еще не установлен.");
            return;
        }
        System.out.println("Клиент устроился на: " + chair.getName());
    }

    public void sit(Chair chair) {
        this.chair = chair;
        sit();
    }
}
