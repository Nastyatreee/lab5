package ru.mirea.lab24.task1;

public class Main {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();

        Complex defaultNum = factory.createComplex();
        Complex z1 = factory.createComplex(6, 8);
        Complex z2 = factory.createComplex(-3, -4);

        System.out.println("Комплексное число по умолчанию: " + defaultNum);
        System.out.println("z1 = " + z1 + ", |z1| = " + z1.modulus());
        System.out.println("z2 = " + z2 + ", |z2| = " + z2.modulus());
    }
}
