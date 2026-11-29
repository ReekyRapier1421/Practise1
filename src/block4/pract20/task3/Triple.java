package block4.pract20.task3;

public class Triple<T extends Comparable<? super T>, V extends Animal & java.io.Serializable, K extends Number> {
    private final T first;
    private final V second;
    private final K third;

    public Triple(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public K getThird() {
        return third;
    }

    public void printClassNames() {
        System.out.println(first.getClass().getName());
        System.out.println(second.getClass().getName());
        System.out.println(third.getClass().getName());
    }
}
