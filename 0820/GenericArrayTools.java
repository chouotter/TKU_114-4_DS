public class GenericArrayTools {

    // 計算 target 在陣列中出現幾次
    static <T> int countMatches(T[] data, T target) {
        if (data == null) {
            return 0;
        }

        int count = 0;

        for (T item : data) {
            if (target == null) {
                if (item == null) {
                    count++;
                }
            } else {
                if (target.equals(item)) {
                    count++;
                }
            }
        }

        return count;
    }

    // 回傳陣列最後一個元素
    static <T> T last(T[] data) {
        if (data == null || data.length == 0) {
            return null;
        }

        return data[data.length - 1];
    }

    // 交換陣列中兩個位置
    static <T> void swap(T[] data, int first, int second) {
        if (data == null || data.length == 0) {
            System.out.println("交換失敗：陣列為 null 或空陣列");
            return;
        }

        if (first < 0 || second < 0 ||
            first >= data.length || second >= data.length) {
            System.out.println("交換失敗：index 不合法");
            return;
        }

        T temp = data[first];
        data[first] = data[second];
        data[second] = temp;
    }

    // 顯示陣列
    static <T> void printArray(T[] data) {
        if (data == null) {
            System.out.println("null");
            return;
        }

        for (T item : data) {
            System.out.print(item + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        // String 測試
        String[] names = {"Amy", "Bob", "Amy", "Tom"};

        System.out.println("=== String 測試 ===");
        System.out.println("Amy 出現次數：" +
                countMatches(names, "Amy"));

        System.out.println("最後一個元素：" +
                last(names));

        System.out.print("交換前：");
        printArray(names);

        swap(names, 0, 3);

        System.out.print("交換後：");
        printArray(names);


        // Integer 測試
        Integer[] numbers = {10, 20, 30, 20, 40};

        System.out.println("\n=== Integer 測試 ===");
        System.out.println("20 出現次數：" +
                countMatches(numbers, 20));

        System.out.println("最後一個元素：" +
                last(numbers));

        swap(numbers, 1, 4);

        System.out.print("交換後：");
        printArray(numbers);


        // null 測試
        System.out.println("\n=== null 測試 ===");

        String[] nullArray = null;

        System.out.println("countMatches：" +
                countMatches(nullArray, "Amy"));

        System.out.println("last：" +
                last(nullArray));

        swap(nullArray, 0, 1);


        // 空陣列測試
        System.out.println("\n=== 空陣列測試 ===");

        String[] emptyArray = {};

        System.out.println("countMatches：" +
                countMatches(emptyArray, "Amy"));

        System.out.println("last：" +
                last(emptyArray));

        swap(emptyArray, 0, 1);


        // 不合法 index
        System.out.println("\n=== 不合法 index 測試 ===");

        swap(names, -1, 2);
        swap(names, 0, 100);


        // 元素本身為 null
        System.out.println("\n=== null 元素測試 ===");

        String[] dataWithNull = {"A", null, "B", null};

        System.out.println("null 出現次數：" +
                countMatches(dataWithNull, null));
    }
}