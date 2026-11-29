package block4.pract20.task3;

public class Test3 {
    public static void main(String[] args) throws Exception {
        Triple<String, Cat, Double> triple=new Triple<>("Java", new Cat(), 3.5);
        System.out.println(triple.getFirst());
        System.out.println(triple.getSecond());
        System.out.println(triple.getThird());
        triple.printClassNames();
    }
}
