package ru.mirea.lab22;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CalcModel {
    private final int maxStackDepth;
    private final List<String> history = new ArrayList<>();

    public CalcModel() {
        this(256);
    }

    public CalcModel(int maxStackDepth) {
        if (maxStackDepth <= 0) {
            throw new RpnException("Максимальная глубина стека должна быть > 0");
        }
        this.maxStackDepth = maxStackDepth;
    }

    public double compute(String rpnExpression) {
        if (rpnExpression == null || rpnExpression.trim().isEmpty()) {
            throw new RpnException("Выражение не задано");
        }

        RpnStack stack = new RpnStack(maxStackDepth);
        String[] parts = rpnExpression.trim().split("\\s+");

        for (String part : parts) {
            switch (part) {
                case "+":
                case "-":
                case "*":
                case "/": {
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(performBinary(a, b, part));
                    break;
                }
                default: {
                    double num = parseOperand(part);
                    stack.push(num);
                    break;
                }
            }
        }

        double answer = stack.pop();
        if (!stack.isEmpty()) {
            throw new RpnException("Выражение неполное: после вычисления в стеке осталось элементов — " + stack.count());
        }

        history.add(rpnExpression.trim() + " = " + prettyPrint(answer));
        return answer;
    }

    private double performBinary(double a, double b, String op) {
        if ("+".equals(op)) {
            return a + b;
        }
        if ("-".equals(op)) {
            return a - b;
        }
        if ("*".equals(op)) {
            return a * b;
        }
        if ("/".equals(op)) {
            if (b == 0.0) {
                throw new RpnException("Деление на ноль запрещено");
            }
            return a / b;
        }
        throw new RpnException("Неподдерживаемая операция: " + op);
    }

    private double parseOperand(String token) {
        try {
            double val = Double.parseDouble(token);
            if (!Double.isFinite(val)) {
                throw new RpnException("Недопустимое числовое значение: " + token);
            }
            return val;
        } catch (NumberFormatException e) {
            throw new RpnException("Неизвестный символ или число: '" + token + "'");
        }
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public void clearHistory() {
        history.clear();
    }

    public static String prettyPrint(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
