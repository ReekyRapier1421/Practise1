package block4.pract21.task3;

import block4.pract21.task2.ArrayStorage;
import java.lang.reflect.Array;

public class IndexedArray<A> extends ArrayStorage<A> {
    public IndexedArray(A array) {
        super(array);
    }

    public Object get(int index) {
        return Array.get(getArray(), index);
    }
}
