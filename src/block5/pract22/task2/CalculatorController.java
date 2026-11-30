package block5.pract22.task2;

import block5.pract22.task1.RpnCalculator;

public class CalculatorController {
    public CalculatorController(RpnCalculator model, CalculatorView view) {
        view.onCalculate(event->{
            try {
                view.showResult("результат: "+model.calculate(view.getExpression()));
            } catch (IllegalArgumentException e) {
                view.showResult(e.getMessage());
            }
        });
    }
}
