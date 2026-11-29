package block4.pract20.task2;

public class Test2 {
    public static void main(String[] args) throws Exception {
        Triple<String, Integer, Double> triple=new Triple<>("Java", 42, 3.5);
        System.out.println(triple.getFirst());
        System.out.println(triple.getSecond());
        System.out.println(triple.getThird());
        triple.printClassNames();
    }
}
