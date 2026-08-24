import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Scanner;

public class CourseTagReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // List：保存原始輸入順序，可以重複
        List<String> tagList = new ArrayList<>();

        // Set：保存不重複的標籤
        Set<String> tagSet = new HashSet<>();

        // Map：統計每個標籤出現次數
        Map<String, Integer> tagCount = new HashMap<>();

        System.out.print("請輸入課程標籤數量：");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.print("請輸入第 " + (i + 1) + " 個標籤：");
            String tag = sc.nextLine().trim();

            // 加入 List
            tagList.add(tag);

            // 加入 Set
            tagSet.add(tag);

            // 統計 Map
            if (tagCount.containsKey(tag)) {
                tagCount.put(tag, tagCount.get(tag) + 1);
            } else {
                tagCount.put(tag, 1);
            }
        }

        System.out.println("\n=== List 原始資料 ===");
        for (String tag : tagList) {
            System.out.println(tag);
        }

        System.out.println("\n=== Set 不重複標籤 ===");
        for (String tag : tagSet) {
            System.out.println(tag);
        }

        System.out.println("\n=== Map 標籤次數統計 ===");
        for (Map.Entry<String, Integer> entry : tagCount.entrySet()) {
            System.out.println(
                    entry.getKey() + "："
                    + entry.getValue() + " 次"
            );
        }

        System.out.println("\n=== 各資料結構用途 ===");
        System.out.println("List：保存所有輸入資料，可以重複，並保留原始順序。");
        System.out.println("Set：只保存不重複的課程標籤。");
        System.out.println("Map：使用標籤作為 Key，出現次數作為 Value，用來統計次數。");

        sc.close();
    }
}