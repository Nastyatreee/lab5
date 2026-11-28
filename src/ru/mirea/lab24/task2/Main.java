package ru.mirea.lab24.task2;

public class Main {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        VictorianChair vc = factory.createVictorianChair();
        client.setChair(vc);
        client.sit();
        System.out.println("  Возраст: " + vc.getAge() + " лет");

        MagicChair mc = factory.createMagicChair();
        client.sit(mc);
        mc.doMagic();

        FunctionalChair fc = factory.createFunctionalChair();
        client.sit(fc);
        System.out.println("  Сумма 42 + 58 = " + fc.sum(42, 58));
    }
}
