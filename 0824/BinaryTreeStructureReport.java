public class BinaryTreeStructureReport {

    // Binary Tree Node
    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // 計算總 node 數量
    public static int size(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + size(root.left) + size(root.right);
    }

    // 計算 leaf 數量
    public static int leafCount(TreeNode root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return leafCount(root.left) + leafCount(root.right);
    }

    // 計算 tree height
    public static int height(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + Math.max(height(root.left), height(root.right));
    }

    // 輸出所有 leaf
    public static void printLeaves(TreeNode root) {
        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            System.out.print(root.data + " ");
            return;
        }

        printLeaves(root.left);
        printLeaves(root.right);
    }

    // 輸出結構報表
    public static void printReport(TreeNode root) {
        if (root == null) {
            System.out.println("Root: null");
            System.out.println("Leaves: none");
            System.out.println("Size: 0");
            System.out.println("Leaf count: 0");
            System.out.println("Height: 0");
            return;
        }

        System.out.println("Root: " + root.data);

        System.out.print("Leaves: ");
        printLeaves(root);
        System.out.println();

        System.out.println("Size: " + size(root));
        System.out.println("Leaf count: " + leafCount(root));
        System.out.println("Height: " + height(root));
    }

    public static void main(String[] args) {

        // =========================
        // 建立至少 7 個 nodes
        // =========================

        TreeNode root = new TreeNode(10);

        root.left = new TreeNode(5);
        root.right = new TreeNode(20);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(7);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(30);

        // Tree:
        //
        //          10
        //        /    \
        //       5      20
        //      / \    /  \
        //     3   7  15  30

        System.out.println("=== Normal Tree ===");
        printReport(root);

        // =========================
        // Empty Tree
        // =========================

        System.out.println();
        System.out.println("=== Empty Tree ===");

        TreeNode emptyTree = null;
        printReport(emptyTree);

        // =========================
        // Single-node Tree
        // =========================

        System.out.println();
        System.out.println("=== Single-node Tree ===");

        TreeNode singleTree = new TreeNode(100);
        printReport(singleTree);
    }
}