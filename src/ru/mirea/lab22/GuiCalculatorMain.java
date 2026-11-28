package ru.mirea.lab22;

import javax.swing.SwingUtilities;

/**
 * Задание 2: Запуск графического RPN-калькулятора (Swing + AWT + MVC).
 */
public class GuiCalculatorMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalcModel model = new CalcModel();
            CalcView view = new CalcView();
            new CalcController(model, view);
            view.setVisible(true);
        });
    }
}
