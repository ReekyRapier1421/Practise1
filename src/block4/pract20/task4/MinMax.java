package block4.pract20.task4;

public class MinMax<T extends Comparable<? super T>> {
    private final T[] values;

    public MinMax(T[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Массив пуст");
        }
        this.values = values.clone();
    }

    public T min() {
        T result = values[0];
        for (T value : values) {
            if (value.compareTo(result) < 0) {
                result = value;
            }
        }
        return result;
    }

    public T max() {
        T result = values[0];
        for (T value : values) {
            if (value.compareTo(result) > 0) {
                result = value;
            }
        }
        return result;
    }
}
