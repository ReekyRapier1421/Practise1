package block4.pract21.task2;

import java.lang.reflect.Array;

public class ArrayStorage<A> {
    private final A array;

    public ArrayStorage(A array) {
        if (array == null || !array.getClass().isArray()) {
            throw new IllegalArgumentException("Ожидается массив");
        }
        this.array = array;
    }

    public A getArray() {
        return array;
    }

    public int size() {
        return Array.getLength(array);
    }
}
