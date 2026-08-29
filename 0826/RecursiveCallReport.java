public class RecursiveCallReport {

    public static int sum(int[] data, int index) {
        // Base case：已經走到陣列尾端
        if (index >= data.length) {
            System.out.println(
                "index=" + index +
                ", base case, return value=0"
            );
            return 0;
        }

        int currentValue = data[index];

        // Recursive call
        int recursiveResult = sum(data, index + 1);

        // 計算這一層要回傳的結果
        int returnValue = currentValue + recursiveResult;

        System.out.println(
            "index=" + index +
            ", current value=" + currentValue +
            ", recursive result=" + recursiveResult +
            ", return value=" + returnValue
        );

        return returnValue;
    }

    public static void test(String name, int[] data) {
        System.out.println("=== " + name + " ===");

        int result = sum(data, 0);

        System.out.println("Final sum = " + result);
        System.out.println();
    }

    public static void main(String[] args) {

        // 一般陣列
        int[] normal = {10, 20, 30, 40};

        // 單一元素
        int[] single = {50};

        // Empty array
        int[] empty = {};

        test("Normal Array", normal);
        test("Single Element", single);
        test("Empty Array", empty);
    }
}