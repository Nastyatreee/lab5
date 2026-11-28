package ru.mirea.lab22;

public class CalculatorTestSuite {
    private int okCount = 0;
    private int errCount = 0;

    private void expectEquals(String title, double expected, double actual) {
        if (Math.abs(expected - actual) < 1e-9) {
            System.out.println("[PASS] " + title + " = " + actual);
            okCount++;
        } else {
            System.out.println("[FAIL] " + title + ": ожидалось " + expected + ", получено " + actual);
            errCount++;
        }
    }

    private void expectError(String title, Runnable action, String expectedText) {
        try {
            action.run();
            System.out.println("[FAIL] " + title + ": ошибка не была обнаружена");
            errCount++;
        } catch (RpnException e) {
            if (e.getMessage() != null && e.getMessage().contains(expectedText)) {
                System.out.println("[PASS] " + title + " -> " + e.getMessage());
                okCount++;
            } else {
                System.out.println("[FAIL] " + title + ": получено '" + e.getMessage() + "'");
                errCount++;
            }
        }
    }

    private void expectTrue(String title, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + title);
            okCount++;
        } else {
            System.out.println("[FAIL] " + title);
            errCount++;
        }
    }

    public static void main(String[] args) {
        CalculatorTestSuite suite = new CalculatorTestSuite();
        CalcModel model = new CalcModel();

        System.out.println("--- 1. Базовые и сложные RPN-выражения ---");
        suite.expectEquals("2 3 +", 5.0, model.compute("2 3 +"));
        suite.expectEquals("2 3 * 4 5 * +", 26.0, model.compute("2 3 * 4 5 * +"));
        suite.expectEquals("2 3 4 5 6 * + - /", 2.0 / (3.0 - (4.0 + (5.0 * 6.0))),
                model.compute("2 3 4 5 6 * + - /"));
        suite.expectEquals("15 7 1 1 + - / 3 * 2 1 1 + + -", 5.0,
                model.compute("15 7 1 1 + - / 3 * 2 1 1 + + -"));
        suite.expectEquals("Вещественные: 4.5 1.5 /", 3.0, model.compute("4.5 1.5 /"));
        suite.expectEquals("Отрицательные: -8 -2 *", 16.0, model.compute("-8 -2 *"));

        System.out.println("\n--- 2. Защита от ошибок пользователя ---");
        suite.expectError("Лишний оператор (1 2 + *)", () -> model.compute("1 2 + *"),
                "Невозможно выполнить POP для пустого стека");
        suite.expectError("Деление на 0 (9 3 3 - /)", () -> model.compute("9 3 3 - /"),
                "Деление на ноль");
        suite.expectError("Незавершенное выражение (5 6 7 +)", () -> model.compute("5 6 7 +"),
                "осталось элементов");
        suite.expectError("Пустой ввод", () -> model.compute("   "), "не задано");
        suite.expectError("Null-ввод", () -> model.compute(null), "не задано");
        suite.expectError("Мусорные символы (2 hello +)", () -> model.compute("2 hello +"),
                "Неизвестный символ");

        System.out.println("\n--- 3. Защита от ошибок программиста (RpnStack) ---");
        suite.expectError("Некорректный размер стека (0)", () -> new RpnStack(0), "больше нуля");
        suite.expectError("Отрицательный размер стека (-5)", () -> new RpnStack(-5), "больше нуля");

        RpnStack stack = new RpnStack(2);
        suite.expectError("POP из пустого стека", stack::pop, "Невозможно выполнить POP для пустого стека");
        suite.expectTrue("Указатель top не стал меньше -1", stack.getTopIndex() == -1);
        suite.expectError("PEEK из пустого стека", stack::peek, "Невозможно выполнить PEEK для пустого стека");

        stack.push(1.0);
        stack.push(2.0);
        suite.expectError("Переполнение при PUSH", () -> stack.push(3.0), "переполнен");
        suite.expectError("Неверная позиция в change()", () -> stack.change(4, 99.0), "вне диапазона");

        CalcModel limitedModel = new CalcModel(2);
        suite.expectError("Переполнение стека калькулятора", () -> limitedModel.compute("1 2 3 + +"), "переполнен");

        System.out.println("\nРезультат: успешно " + suite.okCount + ", ошибок " + suite.errCount);
        if (suite.errCount > 0) {
            System.exit(1);
        }
    }
}
