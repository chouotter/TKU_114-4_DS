import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class EnrollmentCleanup {

    public static void main(String[] args) {

        // 建立包含重複、空白、null 的名單
        List<String> names = new ArrayList<>();

        names.add("Amy");
        names.add("Bob");
        names.add("");
        names.add("Tom");
        names.add(null);
        names.add("Amy");
        names.add("   ");
        names.add("Jack");
        names.add("Bob");
        names.add("Mary");

        // 清理前
        System.out.println("=== 清理前 ===");
        System.out.println(names);

        // 使用 Iterator 移除不合法資料
        Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()) {

            String name = iterator.next();

            if (name == null || name.trim().isEmpty()) {
                iterator.remove();
            }
        }

        // 清理後
        System.out.println("\n=== 清理後 ===");
        System.out.println(names);

        // 使用 Set 找出重複姓名
        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String name : names) {

            // add() 回傳 false，代表已經存在
            if (!seen.add(name)) {
                duplicates.add(name);
            }
        }

        // 重複報告
        System.out.println("\n=== 重複姓名報告 ===");

        if (duplicates.isEmpty()) {
            System.out.println("沒有重複姓名");
        } else {
            for (String name : duplicates) {
                System.out.println(name);
            }
        }

        System.out.println("\n有效資料數：" + names.size());
        System.out.println("重複姓名種類數：" + duplicates.size());
    }
}