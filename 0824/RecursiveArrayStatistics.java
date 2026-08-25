public class RecursiveArrayStatistics {

    // =========================
    // maximum
    // =========================
    public static int maximum(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty.");
        }

        return maximumHelper(array, 0);
    }

    private static int maximumHelper(int[] array, int index) {
        // Base case：走到最後一個元素
        if (index == array.length - 1) {
            return array[index];
        }

        int maxOfRest = maximumHelper(array, index + 1);

        return Math.max(array[index], maxOfRest);
    }


    // =========================
    // minimum
    // =========================
    public static int minimum(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty.");
        }

        return minimumHelper(array, 0);
    }

    private static int minimumHelper(int[] array, int index) {
        // Base case：走到最後一個元素
        if (index == array.length - 1) {
            return array[index];
        }

        int minOfRest = minimumHelper(array, index + 1);

        return Math.min(array[index], minOfRest);
    }


    // =========================
    // countAbove
    // =========================
    public static int countAbove(int[] array, int threshold) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty.");
        }

        return countAboveHelper(array, threshold, 0);
    }

    private static int countAboveHelper(int[] array, int threshold, int index) {
        // Base case：已經走完整個陣列
        if (index == array.length) {
            return 0;
        }

        int count = array[index] > threshold ? 1 : 0;

        return count + countAboveHelper(array, threshold, index + 1);
    }


    // =========================
    // Test
    // =========================
    public static void main(String[] args) {

        int[] numbers = {12, 5, 28, 7, 19, 35, 3};

        System.out.println("=== Recursive Array Statistics ===");

        System.out.println("Maximum: " + maximum(numbers));
        System.out.println("Minimum: " + minimum(numbers));
        System.out.println("Count above 15: " + countAbove(numbers, 15));

        // 測試單一元素
        int[] single = {100};

        System.out.println();
        System.out.println("=== Single Element ===");
        System.out.println("Maximum: " + maximum(single));
        System.out.println("Minimum: " + minimum(single));
        System.out.println("Count above 50: " + countAbove(single, 50));

        // 測試空陣列
        try {
            int[] empty = {};
            maximum(empty);
        } catch (IllegalArgumentException e) {
            System.out.println();
            System.out.println("Empty array error: " + e.getMessage());
        }

        // 測試 null
        try {
            minimum(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Null array error: " + e.getMessage());
        }
    }
}