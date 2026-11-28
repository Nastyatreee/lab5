package ru.mirea.lab22;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalcController implements ActionListener {
    private final CalcModel model;
    private final CalcView view;

    public CalcController(CalcModel model, CalcView view) {
        this.model = model;
        this.view = view;
        this.view.attachListener(this);
        this.view.attachEnterListener(e -> evaluateCurrent());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        String text = view.getExpressionText();

        switch (cmd) {
            case "C":
                view.setExpressionText("");
                view.showResult("Поле очищено", false);
                break;
            case "Back":
                if (!text.isEmpty()) {
                    view.setExpressionText(text.substring(0, text.length() - 1));
                }
                break;
            case "Space":
                if (!text.isEmpty() && !text.endsWith(" ")) {
                    view.setExpressionText(text + " ");
                }
                break;
            case "+/-":
                toggleLastSign(text);
                break;
            case "ClearHistory":
                model.clearHistory();
                view.updateHistory(model.getHistory());
                break;
            case "=":
                evaluateCurrent();
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                String sep = (!text.isEmpty() && !text.endsWith(" ")) ? " " : "";
                view.setExpressionText(text + sep + cmd + " ");
                break;
            default:
                view.setExpressionText(text + cmd);
                break;
        }
    }

    private void toggleLastSign(String text) {
        if (text.isEmpty() || text.endsWith(" ")) {
            view.setExpressionText(text + "-");
            return;
        }
        int lastSpace = text.lastIndexOf(' ');
        String prefix = lastSpace >= 0 ? text.substring(0, lastSpace + 1) : "";
        String last = text.substring(lastSpace + 1);
        if (last.startsWith("-")) {
            view.setExpressionText(prefix + last.substring(1));
        } else {
            view.setExpressionText(prefix + "-" + last);
        }
    }

    private void evaluateCurrent() {
        String expr = view.getExpressionText();
        try {
            double answer = model.compute(expr);
            String formatted = CalcModel.prettyPrint(answer);
            view.setExpressionText(formatted);
            view.showResult("= " + formatted, false);
            view.updateHistory(model.getHistory());
        } catch (RpnException ex) {
            view.showResult("Ошибка: " + ex.getMessage(), true);
        }
    }
}
