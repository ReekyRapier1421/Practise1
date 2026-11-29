package block4.pract21.task2;

import java.util.Arrays;

public class Test2 {
    public static void main(String[] args) throws Exception {
        ArrayStorage<int[]> integers=new ArrayStorage<>(new int[]{1, 2});
        ArrayStorage<long[]> longs=new ArrayStorage<>(new long[]{3L, 4L});
        ArrayStorage<String[]> strings=new ArrayStorage<>(new String[]{"Java"});
        System.out.println(Arrays.toString(integers.getArray()));
        System.out.println(Arrays.toString(longs.getArray()));
        System.out.println(Arrays.toString(strings.getArray()));
    }
}
