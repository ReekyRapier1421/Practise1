package block5.pract22.task2;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import javax.swing.*;

public class CalculatorView extends JPanel {
    private final JTextField expression=new JTextField(24);
    private final JButton calculate=new JButton("вычислить");
    private final JLabel result=new JLabel(" ");

    public CalculatorView() {
        super(new BorderLayout(6, 6));
        add(new JLabel("выражение в ОПН, например 2 3 +"), BorderLayout.NORTH);
        add(expression, BorderLayout.CENTER);
        add(calculate, BorderLayout.EAST);
        add(result, BorderLayout.SOUTH);
    }

    public void onCalculate(ActionListener listener) {
        expression.addActionListener(listener);
        calculate.addActionListener(listener);
    }

    public String getExpression() {
        return expression.getText();
    }

    public void showResult(String text) {
        result.setText(text);
    }
}
