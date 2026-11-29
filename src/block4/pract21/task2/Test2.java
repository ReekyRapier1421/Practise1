package block4.pract21.task2;

import java.util.Arrays;

public class Test2 {
    public static void main(String[] args) throws Exception {
        var integers = new ArrayStorage<>(new int[]{1, 2});
        var longs = new ArrayStorage<>(new long[]{3L, 4L});
        var strings = new ArrayStorage<>(new String[]{"Java"});
        System.out.println(Arrays.toString(integers.getArray()));
        System.out.println(Arrays.toString(longs.getArray()));
        System.out.println(Arrays.toString(strings.getArray()));
    }
}
