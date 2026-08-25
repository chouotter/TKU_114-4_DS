public class SkewedBstReport {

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

    // 插入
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

    // 取得 size
    public int size() {
        return size;
    }

    // 計算高度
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

    // 計算搜尋時的比較次數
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

    // Inorder
    public void printInorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node current) {
        if (current == null) {
            return;
        }

        inorder(current.left);
        System.out.print(current.value + " ");
        inorder(current.right);
    }

    public static void main(String[] args) {

        // ========================================
        // Tree 1：使用排序資料建立 Skewed Tree
        // ========================================

        SkewedBstReport skewedTree = new SkewedBstReport();

        int[] sortedValues = {
            10, 20, 30, 40, 50, 60, 70
        };

        for (int value : sortedValues) {
            skewedTree.insert(value);
        }

        // ========================================
        // Tree 2：使用平衡順序建立
        // ========================================

        SkewedBstReport balancedTree = new SkewedBstReport();

        int[] balancedValues = {
            40, 20, 60, 10, 30, 50, 70
        };

        for (int value : balancedValues) {
            balancedTree.insert(value);
        }

        int target = 70;

        // ========================================
        // 輸出結果
        // ========================================

        System.out.println("=== Skewed Tree ===");

        System.out.print("Inorder: ");
        skewedTree.printInorder();

        System.out.println("Size: "
                + skewedTree.size());

        System.out.println("Height: "
                + skewedTree.height());

        System.out.println("Search target: " + target);

        System.out.println("Comparison count: "
                + skewedTree.searchComparisonCount(target));


        System.out.println();


        System.out.println("=== Balanced Tree ===");

        System.out.print("Inorder: ");
        balancedTree.printInorder();

        System.out.println("Size: "
                + balancedTree.size());

        System.out.println("Height: "
                + balancedTree.height());

        System.out.println("Search target: " + target);

        System.out.println("Comparison count: "
                + balancedTree.searchComparisonCount(target));
    }
}