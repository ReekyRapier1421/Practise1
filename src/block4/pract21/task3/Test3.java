package block4.pract21.task3;

public class Test3 {
    public static void main(String[] args) throws Exception {
        IndexedArray<long[]> numbers=new IndexedArray<>(new long[]{10, 20, 30});
        System.out.println(numbers.get(1));
        IndexedArray<String[]> words=new IndexedArray<>(new String[]{"один", "два"});
        System.out.println(words.get(0));
    }
}
