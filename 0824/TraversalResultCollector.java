import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TraversalResultCollector {

    static class TreeNode {
        String data;
        TreeNode left;
        TreeNode right;

        TreeNode(String data) {
            this.data = data;
        }
    }

    // =========================
    // 1. Preorder
    // Root -> Left -> Right
    // =========================
    public static List<String> preorder(TreeNode root) {
        List<String> result = new ArrayList<>();

        preorderHelper(root, result);

        return result;
    }

    private static void preorderHelper(
            TreeNode root, List<String> result) {

        if (root == null) {
            return;
        }

        result.add(root.data);

        preorderHelper(root.left, result);
        preorderHelper(root.right, result);
    }


    // =========================
    // 2. Inorder
    // Left -> Root -> Right
    // =========================
    public static List<String> inorder(TreeNode root) {
        List<String> result = new ArrayList<>();

        inorderHelper(root, result);

        return result;
    }

    private static void inorderHelper(
            TreeNode root, List<String> result) {

        if (root == null) {
            return;
        }

        inorderHelper(root.left, result);

        result.add(root.data);

        inorderHelper(root.right, result);
    }


    // =========================
    // 3. Postorder
    // Left -> Right -> Root
    // =========================
    public static List<String> postorder(TreeNode root) {
        List<String> result = new ArrayList<>();

        postorderHelper(root, result);

        return result;
    }

    private static void postorderHelper(
            TreeNode root, List<String> result) {

        if (root == null) {
            return;
        }

        postorderHelper(root.left, result);
        postorderHelper(root.right, result);

        result.add(root.data);
    }


    // =========================
    // 4. Level-order
    // 使用 Queue 做 BFS
    // =========================
    public static List<String> levelOrder(TreeNode root) {
        List<String> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            TreeNode current = queue.poll();

            result.add(current.data);

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
                queue.offer(current.right);
            }
        }

        return result;
    }


    // =========================
    // 顯示四種 traversal
    // 只在測試時輸出
    // =========================
    public static void displayResults(TreeNode root) {
        System.out.println("Preorder:   " + preorder(root));
        System.out.println("Inorder:    " + inorder(root));
        System.out.println("Postorder:  " + postorder(root));
        System.out.println("Level-order:" + levelOrder(root));
    }


    public static void main(String[] args) {

        // =========================
        // Test 1: Empty Tree
        // =========================
        System.out.println("=== Empty Tree ===");

        TreeNode emptyTree = null;

        displayResults(emptyTree);


        // =========================
        // Test 2: Single-node Tree
        // =========================
        System.out.println();
        System.out.println("=== Single-node Tree ===");

        TreeNode singleTree = new TreeNode("A");

        displayResults(singleTree);


        // =========================
        // Test 3: Left-skewed Tree
        // =========================
        /*
                A
               /
              B
             /
            C
           /
          D
        */

        System.out.println();
        System.out.println("=== Left-skewed Tree ===");

        TreeNode leftSkewed = new TreeNode("A");

        leftSkewed.left = new TreeNode("B");
        leftSkewed.left.left = new TreeNode("C");
        leftSkewed.left.left.left = new TreeNode("D");

        displayResults(leftSkewed);


        // =========================
        // Test 4: Complete Tree
        // =========================
        /*
                  A
                /   \
               B     C
              / \   / \
             D   E F   G
        */

        System.out.println();
        System.out.println("=== Complete Tree ===");

        TreeNode completeTree = new TreeNode("A");

        completeTree.left = new TreeNode("B");
        completeTree.right = new TreeNode("C");

        completeTree.left.left = new TreeNode("D");
        completeTree.left.right = new TreeNode("E");

        completeTree.right.left = new TreeNode("F");
        completeTree.right.right = new TreeNode("G");

        displayResults(completeTree);
    }
}