import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TraversalTestReport {

    static class TreeNode {
        String data;
        TreeNode left;
        TreeNode right;

        TreeNode(String data) {
            this.data = data;
        }
    }

    // ========================================
    // Preorder: Root -> Left -> Right
    // ========================================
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

    // ========================================
    // Inorder: Left -> Root -> Right
    // ========================================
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

    // ========================================
    // Postorder: Left -> Right -> Root
    // ========================================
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

    // ========================================
    // Level-order: BFS
    // ========================================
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

    // ========================================
    // 顯示單一 traversal 測試結果
    // ========================================
    public static void printTest(
            String name,
            List<String> expected,
            List<String> actual) {

        System.out.println(name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + actual);
        System.out.println(
                "Same:     " +
                (expected.equals(actual) ? "PASS" : "FAIL")
        );
    }

    // ========================================
    // 顯示一棵 Tree 的完整測試
    // ========================================
    public static void testTree(
            String treeName,
            TreeNode root,
            List<String> expectedPreorder,
            List<String> expectedInorder,
            List<String> expectedPostorder,
            List<String> expectedLevelOrder) {

        System.out.println();
        System.out.println("================================");
        System.out.println(treeName);
        System.out.println("================================");

        printTest(
                "Preorder",
                expectedPreorder,
                preorder(root)
        );

        System.out.println();

        printTest(
                "Inorder",
                expectedInorder,
                inorder(root)
        );

        System.out.println();

        printTest(
                "Postorder",
                expectedPostorder,
                postorder(root)
        );

        System.out.println();

        printTest(
                "Level-order",
                expectedLevelOrder,
                levelOrder(root)
        );
    }

    public static void main(String[] args) {

        // ========================================
        // 1. Empty Tree
        // ========================================
        TreeNode empty = null;

        testTree(
                "1. Empty Tree",
                empty,
                List.of(),
                List.of(),
                List.of(),
                List.of()
        );

        // ========================================
        // 2. Single-node Tree
        //
        // A
        // ========================================
        TreeNode single = new TreeNode("A");

        testTree(
                "2. Single-node Tree",
                single,
                List.of("A"),
                List.of("A"),
                List.of("A"),
                List.of("A")
        );

        // ========================================
        // 3. Only-left Tree
        //
        //     A
        //    /
        //   B
        //  /
        // C
        // ========================================
        TreeNode onlyLeft = new TreeNode("A");
        onlyLeft.left = new TreeNode("B");
        onlyLeft.left.left = new TreeNode("C");

        testTree(
                "3. Only-left Tree",
                onlyLeft,
                List.of("A", "B", "C"),
                List.of("C", "B", "A"),
                List.of("C", "B", "A"),
                List.of("A", "B", "C")
        );

        // ========================================
        // 4. Only-right Tree
        //
        // A
        //  \
        //   B
        //    \
        //     C
        // ========================================
        TreeNode onlyRight = new TreeNode("A");
        onlyRight.right = new TreeNode("B");
        onlyRight.right.right = new TreeNode("C");

        testTree(
                "4. Only-right Tree",
                onlyRight,
                List.of("A", "B", "C"),
                List.of("A", "B", "C"),
                List.of("C", "B", "A"),
                List.of("A", "B", "C")
        );

        // ========================================
        // 5. Complete Tree
        //
        //         A
        //       /   \
        //      B     C
        //     / \   / \
        //    D   E F   G
        // ========================================
        TreeNode complete = new TreeNode("A");

        complete.left = new TreeNode("B");
        complete.right = new TreeNode("C");

        complete.left.left = new TreeNode("D");
        complete.left.right = new TreeNode("E");

        complete.right.left = new TreeNode("F");
        complete.right.right = new TreeNode("G");

        testTree(
                "5. Complete Tree",
                complete,
                List.of(
                        "A", "B", "D", "E",
                        "C", "F", "G"
                ),
                List.of(
                        "D", "B", "E", "A",
                        "F", "C", "G"
                ),
                List.of(
                        "D", "E", "B", "F",
                        "G", "C", "A"
                ),
                List.of(
                        "A", "B", "C", "D",
                        "E", "F", "G"
                )
        );

        // ========================================
        // 6. Irregular Tree
        //
        //          A
        //        /   \
        //       B     C
        //        \   /
        //         D E
        //        /
        //       F
        // ========================================
        TreeNode irregular = new TreeNode("A");

        irregular.left = new TreeNode("B");
        irregular.right = new TreeNode("C");

        irregular.left.right = new TreeNode("D");
        irregular.left.right.left = new TreeNode("F");

        irregular.right.left = new TreeNode("E");

        testTree(
                "6. Irregular Tree",
                irregular,
                List.of(
                        "A", "B", "D",
                        "F", "C", "E"
                ),
                List.of(
                        "B", "F", "D",
                        "A", "E", "C"
                ),
                List.of(
                        "F", "D", "B",
                        "E", "C", "A"
                ),
                List.of(
                        "A", "B", "C",
                        "D", "E", "F"
                )
        );
    }
}