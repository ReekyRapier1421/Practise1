package block4.pract18.task7;

public class Test7 {
    public static void main(String[] args) throws Exception {
        try {
            new ThrowsDemo().getKey();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
