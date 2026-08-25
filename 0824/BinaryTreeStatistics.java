public class BinaryTreeStatistics {

    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
        }
    }

    // =========================
    // 1. Size
    // =========================
    public static int size(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + size(root.left) + size(root.right);
    }


    // =========================
    // 2. Sum
    // =========================
    public static int sum(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return root.data
                + sum(root.left)
                + sum(root.right);
    }


    // =========================
    // 3. Maximum
    // =========================
    public static int maximum(TreeNode root) {
        if (root == null) {
            throw new IllegalArgumentException(
                    "Cannot find maximum of an empty tree.");
        }

        return maximumHelper(root);
    }

    private static int maximumHelper(TreeNode root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int leftMax = maximumHelper(root.left);
        int rightMax = maximumHelper(root.right);

        return Math.max(
                root.data,
                Math.max(leftMax, rightMax)
        );
    }


    // =========================
    // 4. Leaf Count
    // =========================
    public static int leafCount(TreeNode root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return leafCount(root.left)
                + leafCount(root.right);
    }


    // =========================
    // 5. Height
    // =========================
    public static int height(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + Math.max(
                height(root.left),
                height(root.right)
        );
    }


    // =========================
    // 6. Contains
    // =========================
    public static boolean contains(TreeNode root, int target) {
        if (root == null) {
            return false;
        }

        if (root.data == target) {
            return true;
        }

        return contains(root.left, target)
                || contains(root.right, target);
    }


    // =========================
    // Main Test
    // =========================
    public static void main(String[] args) {

        /*
                    10
                   /  \
                  5    20
                 / \   / \
                3   7 15  30
        */

        TreeNode root = new TreeNode(10);

        root.left = new TreeNode(5);
        root.right = new TreeNode(20);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(7);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(30);


        System.out.println("=== Binary Tree Statistics ===");

        System.out.println("Size: " + size(root));
        System.out.println("Sum: " + sum(root));
        System.out.println("Maximum: " + maximum(root));
        System.out.println("Leaf count: " + leafCount(root));
        System.out.println("Height: " + height(root));

        System.out.println("Contains 15: "
                + contains(root, 15));

        System.out.println("Contains 99: "
                + contains(root, 99));


        // =========================
        // Empty Tree Test
        // =========================

        System.out.println();
        System.out.println("=== Empty Tree ===");

        TreeNode emptyTree = null;

        System.out.println("Size: " + size(emptyTree));
        System.out.println("Sum: " + sum(emptyTree));
        System.out.println("Leaf count: " + leafCount(emptyTree));
        System.out.println("Height: " + height(emptyTree));
        System.out.println("Contains 10: "
                + contains(emptyTree, 10));

        try {
            System.out.println(
                    "Maximum: " + maximum(emptyTree));
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Maximum error: " + e.getMessage());
        }


        // =========================
        // Negative Tree Test
        // =========================

        System.out.println();
        System.out.println("=== Negative Tree ===");

        TreeNode negativeRoot = new TreeNode(-10);
        negativeRoot.left = new TreeNode(-30);
        negativeRoot.right = new TreeNode(-5);

        System.out.println(
                "Maximum: " + maximum(negativeRoot));
    }
}