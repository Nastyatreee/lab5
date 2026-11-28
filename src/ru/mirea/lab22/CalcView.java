package ru.mirea.lab22;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CalcView extends JFrame {
    private final JTextField inputField;
    private final JLabel resultLabel;
    private final JTextArea historyArea;
    private final List<JButton> allButtons = new ArrayList<>();

    public CalcView() {
        super("RPN Калькулятор (MVC)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(580, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel leftPanel = new JPanel(new BorderLayout(6, 6));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 4));

        JPanel displayBox = new JPanel(new BorderLayout(4, 4));
        inputField = new JTextField();
        inputField.setFont(new Font("Monospaced", Font.PLAIN, 18));
        inputField.setHorizontalAlignment(JTextField.RIGHT);
        displayBox.add(inputField, BorderLayout.NORTH);

        resultLabel = new JLabel("Готов к вводу RPN (числа через пробел)");
        resultLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        resultLabel.setForeground(new Color(40, 70, 120));
        displayBox.add(resultLabel, BorderLayout.SOUTH);

        leftPanel.add(displayBox, BorderLayout.NORTH);

        JPanel keypad = new JPanel(new GridLayout(5, 4, 5, 5));
        String[][] rows = {
                {"C", "Space", "Back", "/"},
                {"7", "8", "9", "*"},
                {"4", "5", "6", "-"},
                {"1", "2", "3", "+"},
                {"+/-", "0", ".", "="}
        };
        for (String[] row : rows) {
            for (String caption : row) {
                JButton button = new JButton(caption);
                button.setFont(new Font("SansSerif", Font.BOLD, 15));
                button.setActionCommand(caption);
                allButtons.add(button);
                keypad.add(button);
            }
        }
        leftPanel.add(keypad, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(4, 4));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(8, 4, 8, 8));
        rightPanel.setPreferredSize(new Dimension(210, 400));

        JLabel historyTitle = new JLabel("История вычислений:");
        historyTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
        rightPanel.add(historyTitle, BorderLayout.NORTH);

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        rightPanel.add(new JScrollPane(historyArea), BorderLayout.CENTER);

        JButton clearHistoryBtn = new JButton("Очистить историю");
        clearHistoryBtn.setActionCommand("ClearHistory");
        allButtons.add(clearHistoryBtn);
        rightPanel.add(clearHistoryBtn, BorderLayout.SOUTH);

        add(leftPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
    }

    public void attachListener(ActionListener listener) {
        for (JButton btn : allButtons) {
            btn.addActionListener(listener);
        }
    }

    public void attachEnterListener(ActionListener listener) {
        inputField.addActionListener(listener);
    }

    public String getExpressionText() {
        return inputField.getText();
    }

    public void setExpressionText(String text) {
        inputField.setText(text);
    }

    public void showResult(String text, boolean error) {
        resultLabel.setText(text);
        resultLabel.setForeground(error ? new Color(185, 25, 25) : new Color(20, 115, 45));
    }

    public void updateHistory(List<String> entries) {
        StringBuilder sb = new StringBuilder();
        for (String entry : entries) {
            sb.append(entry).append("\n----------------------\n");
        }
        historyArea.setText(sb.toString());
    }
}
