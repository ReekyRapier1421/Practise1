package block4.pract21.task1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayConverter {
    public static <T> List<T> toList(T[] array) {
        return new ArrayList<>(Arrays.asList(array));
    }
}
