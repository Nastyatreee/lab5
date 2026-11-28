package ru.mirea.lab24.task2;

public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Вокруг магического стула появляются искры и он меняет цвет!");
    }

    @Override
    public String getName() {
        return "Магический стул";
    }
}
