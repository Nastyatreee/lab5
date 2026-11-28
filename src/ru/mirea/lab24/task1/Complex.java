package ru.mirea.lab24.task1;

public class Complex {
    private final int real;
    private final int image;

    public Complex() {
        this(0, 0);
    }

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public int getReal() {
        return real;
    }

    public int getImage() {
        return image;
    }

    public double modulus() {
        return Math.hypot(real, image);
    }

    @Override
    public String toString() {
        if (image == 0) {
            return String.valueOf(real);
        }
        return image > 0 ? real + " + " + image + "i" : real + " - " + Math.abs(image) + "i";
    }
}
