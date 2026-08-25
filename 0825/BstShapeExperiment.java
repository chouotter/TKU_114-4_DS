public class BstShapeExperiment {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;
    private int size = 0;

    // =========================
    // Insert
    // =========================

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node current, int value) {

        if (current == null) {
            size++;
            return new Node(value);
        }

        if (value < current.value) {
            current.left = insert(current.left, value);
        } else if (value > current.value) {
            current.right = insert(current.right, value);
        }

        return current;
    }

    // =========================
    // Height
    // =========================

    public int height() {
        return height(root);
    }

    private int height(Node current) {

        if (current == null) {
            return 0;
        }

        int leftHeight = height(current.left);
        int rightHeight = height(current.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    // =========================
    // Search Comparison Count
    // =========================

    public int searchComparisonCount(int target) {

        Node current = root;
        int count = 0;

        while (current != null) {

            count++;

            if (target == current.value) {
                return count;
            }

            if (target < current.value) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return count;
    }

    // =========================
    // Total Search Comparisons
    // =========================

    public int totalSearchComparisons(int[] values) {

        int total = 0;

        for (int value : values) {
            total += searchComparisonCount(value);
        }

        return total;
    }

    public int size() {
        return size;
    }

    // =========================
    // Report
    // =========================

    public void printReport(String name, int[] searchValues) {

        System.out.println("=== " + name + " ===");

        System.out.println("Size: " + size());
        System.out.println("Height: " + height());

        System.out.println("Search comparison count:");

        for (int value : searchValues) {

            System.out.println(
                    value + " -> "
                            + searchComparisonCount(value)
            );
        }

        int total = totalSearchComparisons(searchValues);

        System.out.println(
                "Total comparison count: " + total
        );

        double average =
                (double) total / searchValues.length;

        System.out.printf(
                "Average comparison count: %.2f%n",
                average
        );
    }

    public static void main(String[] args) {

        // 相同的 15 個值
        int[] allValues = {
                10, 20, 30, 40, 50,
                60, 70, 80, 90, 100,
                110, 120, 130, 140, 150
        };

        // =====================================
        // Order 1：排序順序
        // 會形成非常歪斜的 BST
        // =====================================

        int[] order1 = {
                10, 20, 30, 40, 50,
                60, 70, 80, 90, 100,
                110, 120, 130, 140, 150
        };

        // =====================================
        // Order 2：平衡順序
        // =====================================

        int[] order2 = {
                80,
                40, 120,
                20, 60, 100, 140,
                10, 30, 50, 70,
                90, 110, 130, 150
        };

        // =====================================
        // Order 3：另一種插入順序
        // =====================================

        int[] order3 = {
                50, 100, 30, 130, 20,
                70, 120, 10, 40, 60,
                90, 110, 150, 80, 140
        };

        BstShapeExperiment tree1 =
                new BstShapeExperiment();

        BstShapeExperiment tree2 =
                new BstShapeExperiment();

        BstShapeExperiment tree3 =
                new BstShapeExperiment();

        for (int value : order1) {
            tree1.insert(value);
        }

        for (int value : order2) {
            tree2.insert(value);
        }

        for (int value : order3) {
            tree3.insert(value);
        }

        tree1.printReport(
                "Order 1 - Sorted",
                allValues
        );

        System.out.println();

        tree2.printReport(
                "Order 2 - Balanced",
                allValues
        );

        System.out.println();

        tree3.printReport(
                "Order 3 - Mixed",
                allValues
        );

        System.out.println();

        // =====================================
        // Summary
        // =====================================

        System.out.println("=== Summary ===");

        System.out.println(
                "Order 1 Height: "
                        + tree1.height()
                        + ", Total Comparisons: "
                        + tree1.totalSearchComparisons(allValues)
        );

        System.out.println(
                "Order 2 Height: "
                        + tree2.height()
                        + ", Total Comparisons: "
                        + tree2.totalSearchComparisons(allValues)
        );

        System.out.println(
                "Order 3 Height: "
                        + tree3.height()
                        + ", Total Comparisons: "
                        + tree3.totalSearchComparisons(allValues)
        );
    }
}