public class TreeShapeComparison {

    // =========================
    // Node
    // =========================
    static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    // =========================
    // BST
    // =========================
    static class Bst {
        Node root;

        // ---------- add ----------
        public boolean add(int key) {

            if (root == null) {
                root = new Node(key);
                return true;
            }

            Node current = root;

            while (true) {

                if (key == current.key) {
                    return false;
                }

                if (key < current.key) {

                    if (current.left == null) {
                        current.left = new Node(key);
                        return true;
                    }

                    current = current.left;

                } else {

                    if (current.right == null) {
                        current.right = new Node(key);
                        return true;
                    }

                    current = current.right;
                }
            }
        }

        // ---------- height ----------
        public int height() {
            return height(root);
        }

        private int height(Node node) {

            if (node == null) {
                return 0;
            }

            int leftHeight = height(node.left);
            int rightHeight = height(node.right);

            return 1 + Math.max(
                leftHeight,
                rightHeight
            );
        }

        // ---------- search comparison ----------
        public int searchComparisons(int key) {

            Node current = root;
            int comparisons = 0;

            while (current != null) {

                comparisons++;

                if (key == current.key) {
                    return comparisons;
                }

                if (key < current.key) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }

            return comparisons;
        }

        // ---------- total comparisons ----------
        public int totalSearchComparisons(
                int[] keys) {

            int total = 0;

            for (int key : keys) {
                total += searchComparisons(key);
            }

            return total;
        }
    }

    // =========================
    // 建立 BST
    // =========================
    static Bst buildTree(int[] order) {

        Bst bst = new Bst();

        for (int key : order) {
            bst.add(key);
        }

        return bst;
    }

    // =========================
    // 輸出比較結果
    // =========================
    static void printReport(
            String name,
            Bst bst,
            int[] allKeys,
            int missingKey) {

        System.out.println(
            "=== " + name + " ==="
        );

        System.out.println(
            "Height: " +
            bst.height()
        );

        System.out.println(
            "All key search comparison total: " +
            bst.totalSearchComparisons(allKeys)
        );

        System.out.println(
            "Missing key " +
            missingKey +
            " comparison count: " +
            bst.searchComparisons(missingKey)
        );

        System.out.println();
    }

    // =========================
    // main
    // =========================
    public static void main(String[] args) {

        // 相同的 15 個 key
        int[] allKeys = {
            1, 2, 3, 4, 5,
            6, 7, 8, 9, 10,
            11, 12, 13, 14, 15
        };

        // =========================
        // 1. 升冪
        // =========================
        int[] ascending = {
            1, 2, 3, 4, 5,
            6, 7, 8, 9, 10,
            11, 12, 13, 14, 15
        };

        // =========================
        // 2. 降冪
        // =========================
        int[] descending = {
            15, 14, 13, 12, 11,
            10, 9, 8, 7, 6,
            5, 4, 3, 2, 1
        };

        // =========================
        // 3. 接近平衡
        // =========================
        int[] balanced = {
            8,
            4, 12,
            2, 6, 10, 14,
            1, 3, 5, 7,
            9, 11, 13, 15
        };

        // 建立三棵 BST
        Bst ascendingTree =
            buildTree(ascending);

        Bst descendingTree =
            buildTree(descending);

        Bst balancedTree =
            buildTree(balanced);

        // 使用不存在的 key
        int missingKey = 16;

        System.out.println(
            "=== Tree Shape Comparison ==="
        );

        System.out.println();

        // =========================
        // 個別報表
        // =========================
        printReport(
            "Ascending Order",
            ascendingTree,
            allKeys,
            missingKey
        );

        printReport(
            "Descending Order",
            descendingTree,
            allKeys,
            missingKey
        );

        printReport(
            "Near Balanced Order",
            balancedTree,
            allKeys,
            missingKey
        );

        // =========================
        // Summary
        // =========================
        System.out.println(
            "=== Summary ==="
        );

        System.out.printf(
            "%-20s %-10s %-20s %-20s%n",
            "Tree",
            "Height",
            "Total Comparisons",
            "Missing Comparisons"
        );

        System.out.printf(
            "%-20s %-10d %-20d %-20d%n",
            "Ascending",
            ascendingTree.height(),
            ascendingTree.totalSearchComparisons(allKeys),
            ascendingTree.searchComparisons(missingKey)
        );

        System.out.printf(
            "%-20s %-10d %-20d %-20d%n",
            "Descending",
            descendingTree.height(),
            descendingTree.totalSearchComparisons(allKeys),
            descendingTree.searchComparisons(missingKey)
        );

        System.out.printf(
            "%-20s %-10d %-20d %-20d%n",
            "Near Balanced",
            balancedTree.height(),
            balancedTree.totalSearchComparisons(allKeys),
            balancedTree.searchComparisons(missingKey)
        );
    }
}