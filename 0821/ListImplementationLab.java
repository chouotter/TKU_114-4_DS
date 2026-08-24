import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListImplementationLab {

    // 尾端新增
    public static void addToEnd(List<Integer> list, int value) {
        list.add(value);
    }

    // 指定位置插入
    public static void insertAt(List<Integer> list, int index, int value) {
        if (index >= 0 && index <= list.size()) {
            list.add(index, value);
        } else {
            System.out.println("插入位置不合法：" + index);
        }
    }

    // 搜尋
    public static int search(List<Integer> list, int value) {
        return list.indexOf(value);
    }

    // 刪除指定數值
    public static boolean removeValue(List<Integer> list, int value) {
        return list.remove(Integer.valueOf(value));
    }

    // 計算總和
    public static int calculateSum(List<Integer> list) {
        int sum = 0;

        for (int value : list) {
            sum += value;
        }

        return sum;
    }

    // 測試 List
    public static void testList(String name, List<Integer> list) {
        System.out.println("===== " + name + " =====");

        // 尾端新增
        addToEnd(list, 10);
        addToEnd(list, 20);
        addToEnd(list, 30);

        System.out.println("尾端新增後：" + list);

        // 指定位置插入
        insertAt(list, 1, 15);
        System.out.println("在 index 1 插入 15：" + list);

        // 搜尋
        int index = search(list, 20);
        System.out.println("搜尋 20，index = " + index);

        // 刪除
        boolean removed = removeValue(list, 15);
        System.out.println("刪除 15：" + removed);
        System.out.println("刪除後：" + list);

        // 總和
        System.out.println("總和：" + calculateSum(list));

        System.out.println();
    }

    public static void main(String[] args) {

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        testList("ArrayList", arrayList);
        testList("LinkedList", linkedList);

        System.out.println("===== 內部成本差異 =====");
        System.out.println("ArrayList 使用動態陣列儲存資料。");
        System.out.println("依索引存取速度快，但中間插入或刪除時可能需要移動其他元素。");
        System.out.println();
        System.out.println("LinkedList 使用節點互相連結。");
        System.out.println("插入與刪除節點時不需要大量搬移元素，");
        System.out.println("但依索引搜尋時需要從前面逐一走訪，因此通常較慢。");
    }
}