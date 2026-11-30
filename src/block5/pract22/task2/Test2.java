package block5.pract22.task2;

import block5.pract22.task1.RpnCalculator;
import javax.swing.*;

public class Test2 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame=new JFrame("Калькулятор");
            CalculatorView view=new CalculatorView();
            new CalculatorController(new RpnCalculator(), view);
            frame.setContentPane(view);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
