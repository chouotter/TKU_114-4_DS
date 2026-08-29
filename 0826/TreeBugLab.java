public class TreeBugLab {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    // ==========================================
    // Bug 1：Search 方向相反
    // ==========================================

    static boolean buggySearch(Node node, int target) {
        while (node != null) {

            if (target == node.value) {
                return true;
            }

            // BUG：
            // target 比目前節點小，卻往右走
            if (target < node.value) {
                node = node.right;
            } else {
                node = node.left;
            }
        }

        return false;
    }

    static boolean fixedSearch(Node node, int target) {
        while (node != null) {

            if (target == node.value) {
                return true;
            }

            if (target < node.value) {
                node = node.left;
            } else {
                node = node.right;
            }
        }

        return false;
    }

    // ==========================================
    // Bug 2：Inorder 順序錯誤
    // ==========================================

    static String buggyInorder(Node node) {
        if (node == null) {
            return "";
        }

        // BUG：
        // Root → Left → Right
        // 這其實是 preorder
        return node.value + " "
                + buggyInorder(node.left)
                + buggyInorder(node.right);
    }

    static String fixedInorder(Node node) {
        if (node == null) {
            return "";
        }

        // 正確：
        // Left → Root → Right
        return fixedInorder(node.left)
                + node.value + " "
                + fixedInorder(node.right);
    }

    // ==========================================
    // Bug 3：Delete 遺失 Child
    // ==========================================

    static Node buggyDelete(Node node, int target) {

        if (node == null) {
            return null;
        }

        if (target < node.value) {
            node.left = buggyDelete(node.left, target);

        } else if (target > node.value) {
            node.right = buggyDelete(node.right, target);

        } else {

            // BUG：
            // 刪除節點時直接 return null
            // 如果 node 還有 child，
            // child 也一起不見了
            return null;
        }

        return node;
    }

    static Node fixedDelete(Node node, int target) {

        if (node == null) {
            return null;
        }

        if (target < node.value) {

            node.left = fixedDelete(
                    node.left,
                    target
            );

        } else if (target > node.value) {

            node.right = fixedDelete(
                    node.right,
                    target
            );

        } else {

            // 沒有 left child
            if (node.left == null) {
                return node.right;
            }

            // 沒有 right child
            if (node.right == null) {
                return node.left;
            }

            // Two children
            Node successor = findMin(node.right);

            node.value = successor.value;

            node.right = fixedDelete(
                    node.right,
                    successor.value
            );
        }

        return node;
    }

    static Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    // ==========================================
    // Bug 4：Validation 只檢查直接 Child
    // ==========================================

    static boolean buggyValidate(Node node) {

        if (node == null) {
            return true;
        }

        // 只檢查直接 left child
        if (node.left != null &&
                node.left.value >= node.value) {
            return false;
        }

        // 只檢查直接 right child
        if (node.right != null &&
                node.right.value <= node.value) {
            return false;
        }

        // BUG：
        // 沒有檢查祖先節點給的範圍
        return buggyValidate(node.left)
                && buggyValidate(node.right);
    }

    static boolean fixedValidate(Node node) {

        return fixedValidate(
                node,
                Long.MIN_VALUE,
                Long.MAX_VALUE
        );
    }

    static boolean fixedValidate(
            Node node,
            long min,
            long max) {

        if (node == null) {
            return true;
        }

        if (node.value <= min ||
                node.value >= max) {
            return false;
        }

        return fixedValidate(
                node.left,
                min,
                node.value
        )
        &&
        fixedValidate(
                node.right,
                node.value,
                max
        );
    }

    // ==========================================
    // Test 1：Search
    // ==========================================

    static void testSearchBug() {

        System.out.println(
                "=== Bug 1: Search Direction ==="
        );

        /*
              10
             /
            5
        */

        Node root = new Node(10);
        root.left = new Node(5);

        System.out.println("Tree: 10 with left child 5");
        System.out.println("Search target: 5");

        System.out.println(
                "Buggy result : "
                        + buggySearch(root, 5)
        );

        System.out.println(
                "Fixed result : "
                        + fixedSearch(root, 5)
        );

        System.out.println();
    }

    // ==========================================
    // Test 2：Inorder
    // ==========================================

    static void testInorderBug() {

        System.out.println(
                "=== Bug 2: Inorder Order ==="
        );

        /*
              2
             / \
            1   3
        */

        Node root = new Node(2);
        root.left = new Node(1);
        root.right = new Node(3);

        System.out.println(
                "Expected     : 1 2 3"
        );

        System.out.println(
                "Buggy result : "
                        + buggyInorder(root).trim()
        );

        System.out.println(
                "Fixed result : "
                        + fixedInorder(root).trim()
        );

        System.out.println();
    }

    // ==========================================
    // Test 3：Delete
    // ==========================================

    static void testDeleteBug() {

        System.out.println(
                "=== Bug 3: Delete Lost Child ==="
        );

        /*
              10
             /
            5
             \
              7
        */

        Node buggyRoot = new Node(10);
        buggyRoot.left = new Node(5);
        buggyRoot.left.right = new Node(7);

        Node fixedRoot = new Node(10);
        fixedRoot.left = new Node(5);
        fixedRoot.left.right = new Node(7);

        System.out.println(
                "Before delete : 5 7 10"
        );

        // 刪除有一個 child 的 5
        buggyRoot = buggyDelete(
                buggyRoot,
                5
        );

        fixedRoot = fixedDelete(
                fixedRoot,
                5
        );

        System.out.println(
                "Buggy result  : "
                        + fixedInorder(buggyRoot).trim()
        );

        System.out.println(
                "Fixed result  : "
                        + fixedInorder(fixedRoot).trim()
        );

        System.out.println(
                "Expected      : 7 10"
        );

        System.out.println();
    }

    // ==========================================
    // Test 4：Validation
    // ==========================================

    static void testValidationBug() {

        System.out.println(
                "=== Bug 4: Validation ==="
        );

        /*
               10
              /  \
             5    15
                 /
                6

           6 < 15，所以直接 child 看起來正確

           但是 6 在 10 的右子樹
           所以應該 > 10

           因此整棵樹其實不是 BST
        */

        Node root = new Node(10);

        root.left = new Node(5);
        root.right = new Node(15);

        root.right.left = new Node(6);

        System.out.println(
                "Buggy result : "
                        + buggyValidate(root)
        );

        System.out.println(
                "Fixed result : "
                        + fixedValidate(root)
        );

        System.out.println(
                "Expected     : false"
        );

        System.out.println();
    }

    // ==========================================
    // Main
    // ==========================================

    public static void main(String[] args) {

        testSearchBug();

        testInorderBug();

        testDeleteBug();

        testValidationBug();
    }
}