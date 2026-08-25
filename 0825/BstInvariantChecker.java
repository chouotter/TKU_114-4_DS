public class BstInvariantChecker {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    // 使用 min / max boundary 驗證 BST
    public static boolean isValidBST(Node root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean isValidBST(Node current, long min, long max) {

        if (current == null) {
            return true;
        }

        // current 必須嚴格介於 min 和 max 之間
        if (current.value <= min || current.value >= max) {
            return false;
        }

        // 左子樹最大值不能超過 current.value
        // 右子樹最小值不能低於 current.value
        return isValidBST(current.left, min, current.value)
                && isValidBST(current.right, current.value, max);
    }

    // 顯示測試結果
    public static void printResult(
            String testName,
            Node root,
            boolean expected) {

        boolean actual = isValidBST(root);

        System.out.println("=== " + testName + " ===");
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + actual);
        System.out.println(
                "Result:   " + (expected == actual ? "PASS" : "FAIL")
        );
        System.out.println();
    }

    public static void main(String[] args) {

        // =====================================
        // Test 1：Valid BST
        //
        //         50
        //       /    \
        //     30      70
        //    / \      / \
        //   20 40    60 80
        // =====================================

        Node validTree = new Node(50);

        validTree.left = new Node(30);
        validTree.right = new Node(70);

        validTree.left.left = new Node(20);
        validTree.left.right = new Node(40);

        validTree.right.left = new Node(60);
        validTree.right.right = new Node(80);


        // =====================================
        // Test 2：Deep Violation #1
        //
        //         50
        //       /    \
        //     30      70
        //       \
        //        60   <-- 錯誤
        //
        // 60 雖然 > 30
        // 但是它位於 50 的左子樹
        // 所以必須 < 50
        // =====================================

        Node invalidTree1 = new Node(50);

        invalidTree1.left = new Node(30);
        invalidTree1.right = new Node(70);

        invalidTree1.left.right = new Node(60);


        // =====================================
        // Test 3：Deep Violation #2
        //
        //         50
        //       /    \
        //     30      70
        //             /
        //            40   <-- 錯誤
        //
        // 40 雖然 < 70
        // 但是位於 50 的右子樹
        // 所以必須 > 50
        // =====================================

        Node invalidTree2 = new Node(50);

        invalidTree2.left = new Node(30);
        invalidTree2.right = new Node(70);

        invalidTree2.right.left = new Node(40);


        // =====================================
        // Test 4：Deep Violation #3
        //
        //           50
        //         /    \
        //       30      70
        //      /       /
        //     20      60
        //               \
        //                90  <-- 錯誤
        //
        // 90 > 60，所以只看 parent 好像正確
        // 但 90 位於 70 的左子樹
        // 因此必須 < 70
        // =====================================

        Node invalidTree3 = new Node(50);

        invalidTree3.left = new Node(30);
        invalidTree3.right = new Node(70);

        invalidTree3.left.left = new Node(20);

        invalidTree3.right.left = new Node(60);
        invalidTree3.right.left.right = new Node(90);


        // =====================================
        // 執行測試
        // =====================================

        printResult(
                "Valid Tree",
                validTree,
                true
        );

        printResult(
                "Deep Violation 1",
                invalidTree1,
                false
        );

        printResult(
                "Deep Violation 2",
                invalidTree2,
                false
        );

        printResult(
                "Deep Violation 3",
                invalidTree3,
                false
        );
    }
}