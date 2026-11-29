package block4.pract20.task4;

public class Test4 {
    public static void main(String[] args) throws Exception {
        MinMax<Integer> numbers=new MinMax<>(new Integer[]{8,-2, 3});
        System.out.println(numbers.min());
        System.out.println(numbers.max());
        System.out.println(Calculator.sum(8, 2.5));
        System.out.println(Calculator.multiply(8, 2.5));
        System.out.println(Calculator.divide(8, 2.5));
        System.out.println(Calculator.subtraction(8, 2.5));
    }
}
