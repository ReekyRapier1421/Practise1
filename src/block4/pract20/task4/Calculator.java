package block4.pract20.task4;

public class Calculator {
    public static <A extends Number, B extends Number> double sum(A a, B b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static <A extends Number, B extends Number> double multiply(A a, B b) {
        return a.doubleValue() * b.doubleValue();
    }

    public static <A extends Number, B extends Number> double divide(A a, B b) {
        return a.doubleValue() / b.doubleValue();
    }

    public static <A extends Number, B extends Number> double subtraction(A a, B b) {
        return a.doubleValue() - b.doubleValue();
    }
}
