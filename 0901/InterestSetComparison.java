import java.util.HashSet;
import java.util.Set;

public class InterestSetComparison {

    // 聯集：兩個 Set 的所有元素
    public static Set<String> union(
            Set<String> first,
            Set<String> second) {

        Set<String> result = new HashSet<>(first);
        result.addAll(second);

        return result;
    }

    // 交集：兩個 Set 都有的元素
    public static Set<String> intersection(
            Set<String> first,
            Set<String> second) {

        Set<String> result = new HashSet<>(first);
        result.retainAll(second);

        return result;
    }

    // 只有 first 有的元素
    public static Set<String> firstOnly(
            Set<String> first,
            Set<String> second) {

        Set<String> result = new HashSet<>(first);
        result.removeAll(second);

        return result;
    }

    // 只有 second 有的元素
    public static Set<String> secondOnly(
            Set<String> first,
            Set<String> second) {

        Set<String> result = new HashSet<>(second);
        result.removeAll(first);

        return result;
    }

    public static void main(String[] args) {

        Set<String> first = new HashSet<>();
        first.add("Music");
        first.add("Gaming");
        first.add("Coding");
        first.add("Basketball");

        Set<String> second = new HashSet<>();
        second.add("Music");
        second.add("Travel");
        second.add("Coding");
        second.add("Movies");

        System.out.println("First  = " + first);
        System.out.println("Second = " + second);

        System.out.println();

        System.out.println(
            "Union = " + union(first, second)
        );

        System.out.println(
            "Intersection = " + intersection(first, second)
        );

        System.out.println(
            "First only = " + firstOnly(first, second)
        );

        System.out.println(
            "Second only = " + secondOnly(first, second)
        );

        System.out.println();

        // 確認原本的 Set 沒有被修改
        System.out.println("=== Original Sets ===");
        System.out.println("First  = " + first);
        System.out.println("Second = " + second);
    }
}