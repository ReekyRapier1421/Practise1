package block4.pract21.task5;

import java.util.ArrayList;

public class Test5 {
    public static void main(String[] args) throws Exception {
        System.out.println(new Solution<>("Java", 2.5, 7));
        ArrayList<String> keys=Solution.newArrayList("один", "два");
        ArrayList<Integer> values=Solution.newArrayList(1, 2);
        System.out.println(keys);
        System.out.println(Solution.newHashSet(1, 2, 1));
        System.out.println(Solution.newHashMap(keys, values));
    }
}
