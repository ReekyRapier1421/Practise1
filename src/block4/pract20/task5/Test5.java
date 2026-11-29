package block4.pract20.task5;

public class Test5 {
    public static void main(String[] args) throws Exception {
        Matrix<Integer> a=new Matrix<>(new Integer[][]{{1, 2}, {3, 4}});
        Matrix<Double> b=new Matrix<>(new Double[][]{{0.5, 1.0}, {2.0, 3.0}});
        System.out.println(a.add(b));
        System.out.println(a.subtract(b));
        System.out.println(a.multiply(b));
    }
}
