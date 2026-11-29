package block4.pract21.task5;

public class Test5 {
    public static void main(String[] args) throws Exception {
        System.out.println(new Solution<>("Java", 2.5, 7));
        var keys = Solution.newArrayList("один", "два");
        var values = Solution.newArrayList(1, 2);
        System.out.println(keys);
        System.out.println(Solution.newHashSet(1, 2, 1));
        System.out.println(Solution.newHashMap(keys, values));
    }
}
