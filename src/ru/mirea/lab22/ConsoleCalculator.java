package ru.mirea.lab22;

import java.util.Scanner;

public class ConsoleCalculator {
    public static void main(String[] args) {
        CalcModel model = new CalcModel();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== RPN-калькулятор (консольный режим) ===");
        System.out.println("Пример ввода: 2 3 4 5 6 * + - /");
        System.out.println("Команда 'q' — завершить работу.");

        while (true) {
            System.out.print("RPN> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();
            if ("q".equalsIgnoreCase(input) || "quit".equalsIgnoreCase(input)) {
                break;
            }
            if (input.isEmpty()) {
                continue;
            }
            try {
                double res = model.compute(input);
                System.out.println("Результат: " + CalcModel.prettyPrint(res));
            } catch (RpnException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
