import java.util.ArrayList;
import java.util.List;

public class CompleteBstTestSuite {

    // =========================
    // BST Node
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
    // Binary Search Tree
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

        // ---------- find ----------
        public boolean find(int key) {

            Node current = root;

            while (current != null) {

                if (key == current.key) {
                    return true;
                }

                if (key < current.key) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }

            return false;
        }

        // ---------- remove ----------
        public boolean remove(int key) {

            if (!find(key)) {
                return false;
            }

            root = removeRecursive(root, key);

            return true;
        }

        private Node removeRecursive(Node node, int key) {

            if (node == null) {
                return null;
            }

            if (key < node.key) {

                node.left =
                    removeRecursive(node.left, key);

            } else if (key > node.key) {

                node.right =
                    removeRecursive(node.right, key);

            } else {

                // 沒有左 child
                if (node.left == null) {
                    return node.right;
                }

                // 沒有右 child
                if (node.right == null) {
                    return node.left;
                }

                // 有兩個 children
                Node successor = findMin(node.right);

                node.key = successor.key;

                node.right =
                    removeRecursive(
                        node.right,
                        successor.key
                    );
            }

            return node;
        }

        private Node findMin(Node node) {

            Node current = node;

            while (current.left != null) {
                current = current.left;
            }

            return current;
        }

        // ---------- size ----------
        public int size() {
            return size(root);
        }

        private int size(Node node) {

            if (node == null) {
                return 0;
            }

            return 1
                + size(node.left)
                + size(node.right);
        }

        // ---------- inorder ----------
        public List<Integer> inorder() {

            List<Integer> result =
                new ArrayList<>();

            inorder(root, result);

            return result;
        }

        private void inorder(
                Node node,
                List<Integer> result) {

            if (node == null) {
                return;
            }

            inorder(node.left, result);

            result.add(node.key);

            inorder(node.right, result);
        }

        // ---------- range query ----------
        public List<Integer> range(
                int low,
                int high) {

            List<Integer> result =
                new ArrayList<>();

            range(root, low, high, result);

            return result;
        }

        private void range(
                Node node,
                int low,
                int high,
                List<Integer> result) {

            if (node == null) {
                return;
            }

            if (node.key > low) {
                range(
                    node.left,
                    low,
                    high,
                    result
                );
            }

            if (node.key >= low &&
                node.key <= high) {

                result.add(node.key);
            }

            if (node.key < high) {
                range(
                    node.right,
                    low,
                    high,
                    result
                );
            }
        }

        // ---------- BST invariant ----------
        public boolean isValidBst() {
            return isValidBst(
                root,
                Long.MIN_VALUE,
                Long.MAX_VALUE
            );
        }

        private boolean isValidBst(
                Node node,
                long min,
                long max) {

            if (node == null) {
                return true;
            }

            if (node.key <= min ||
                node.key >= max) {

                return false;
            }

            return isValidBst(
                    node.left,
                    min,
                    node.key
                )
                &&
                isValidBst(
                    node.right,
                    node.key,
                    max
                );
        }
    }

    // =========================
    // Test Counter
    // =========================
    static int passed = 0;
    static int failed = 0;

    // =========================
    // 自訂 check
    // =========================
    static void check(
            String description,
            boolean condition) {

        if (condition) {

            System.out.println(
                "[PASS] " + description
            );

            passed++;

        } else {

            System.out.println(
                "[FAIL] " + description
            );

            failed++;
        }
    }

    // =========================
    // main
    // =========================
    public static void main(String[] args) {

        // =====================================
        // 1. Empty BST
        // =====================================

        System.out.println(
            "=== Empty Tree Tests ==="
        );

        Bst empty = new Bst();

        check(
            "Empty tree size is 0",
            empty.size() == 0
        );

        check(
            "Find missing value in empty tree",
            !empty.find(10)
        );

        check(
            "Remove from empty tree returns false",
            !empty.remove(10)
        );

        check(
            "Empty inorder result",
            empty.inorder().isEmpty()
        );

        check(
            "Empty BST invariant is valid",
            empty.isValidBst()
        );

        // =====================================
        // 建立主要 BST
        // =====================================

        /*
         *
         *          50
         *        /    \
         *      30      70
         *     /  \    /  \
         *   20   40  60   80
         *   /
         * 10
         *
         */

        Bst bst = new Bst();

        bst.add(50);
        bst.add(30);
        bst.add(70);
        bst.add(20);
        bst.add(40);
        bst.add(60);
        bst.add(80);
        bst.add(10);

        System.out.println();
        System.out.println(
            "=== Add / Find Tests ==="
        );

        // =====================================
        // 2. Root
        // =====================================

        check(
            "Root is 50",
            bst.root != null &&
            bst.root.key == 50
        );

        check(
            "Find root 50",
            bst.find(50)
        );

        // =====================================
        // 3. Normal find
        // =====================================

        check(
            "Find left node 30",
            bst.find(30)
        );

        check(
            "Find right node 70",
            bst.find(70)
        );

        check(
            "Find deep node 10",
            bst.find(10)
        );

        // =====================================
        // 4. Missing
        // =====================================

        check(
            "Missing key 999",
            !bst.find(999)
        );

        // =====================================
        // 5. Duplicate
        // =====================================

        int sizeBeforeDuplicate =
            bst.size();

        check(
            "Duplicate 50 rejected",
            !bst.add(50)
        );

        check(
            "Size unchanged after duplicate",
            bst.size() ==
            sizeBeforeDuplicate
        );

        // =====================================
        // 6. Size
        // =====================================

        check(
            "Tree contains 8 nodes",
            bst.size() == 8
        );

        // =====================================
        // 7. Inorder
        // =====================================

        check(
            "Inorder sorted",
            bst.inorder().equals(
                List.of(
                    10,
                    20,
                    30,
                    40,
                    50,
                    60,
                    70,
                    80
                )
            )
        );

        // =====================================
        // 8. Range Query
        // =====================================

        System.out.println();
        System.out.println(
            "=== Range Tests ==="
        );

        check(
            "Range 30~70",
            bst.range(30, 70).equals(
                List.of(
                    30,
                    40,
                    50,
                    60,
                    70
                )
            )
        );

        check(
            "Range 35~65",
            bst.range(35, 65).equals(
                List.of(
                    40,
                    50,
                    60
                )
            )
        );

        check(
            "Range with no result",
            bst.range(100, 200).isEmpty()
        );

        check(
            "Range exact key 50",
            bst.range(50, 50).equals(
                List.of(50)
            )
        );

        // =====================================
        // 9. Remove Leaf
        // =====================================

        System.out.println();
        System.out.println(
            "=== Remove Leaf Tests ==="
        );

        check(
            "Remove leaf 10",
            bst.remove(10)
        );

        check(
            "Leaf 10 no longer exists",
            !bst.find(10)
        );

        check(
            "BST valid after removing leaf",
            bst.isValidBst()
        );

        // =====================================
        // 10. Remove One Child
        // =====================================

        /*
         * 現在：
         *
         *       30
         *      /  \
         *    20   40
         *
         * 為了測 one child
         * 加入 25
         *
         *    20
         *      \
         *      25
         */

        bst.add(25);

        System.out.println();
        System.out.println(
            "=== Remove One Child Tests ==="
        );

        check(
            "20 exists before remove",
            bst.find(20)
        );

        check(
            "Remove node 20 with one child",
            bst.remove(20)
        );

        check(
            "20 no longer exists",
            !bst.find(20)
        );

        check(
            "Child 25 still exists",
            bst.find(25)
        );

        check(
            "BST valid after one-child remove",
            bst.isValidBst()
        );

        // =====================================
        // 11. Remove Two Children
        // =====================================

        System.out.println();
        System.out.println(
            "=== Remove Two Children Tests ==="
        );

        check(
            "70 exists before remove",
            bst.find(70)
        );

        check(
            "Remove 70 with two children",
            bst.remove(70)
        );

        check(
            "70 no longer exists",
            !bst.find(70)
        );

        check(
            "60 still exists",
            bst.find(60)
        );

        check(
            "80 still exists",
            bst.find(80)
        );

        check(
            "BST valid after two-child remove",
            bst.isValidBst()
        );

        // =====================================
        // 12. Missing Remove
        // =====================================

        System.out.println();
        System.out.println(
            "=== Missing Remove Test ==="
        );

        int sizeBeforeMissing =
            bst.size();

        check(
            "Remove missing 999 returns false",
            !bst.remove(999)
        );

        check(
            "Size unchanged after missing remove",
            bst.size() ==
            sizeBeforeMissing
        );

        // =====================================
        // 13. Remove Root
        // =====================================

        System.out.println();
        System.out.println(
            "=== Root Remove Tests ==="
        );

        check(
            "Remove root 50",
            bst.remove(50)
        );

        check(
            "Old root 50 no longer exists",
            !bst.find(50)
        );

        check(
            "BST valid after root remove",
            bst.isValidBst()
        );

        // =====================================
        // Final Report
        // =====================================

        System.out.println();
        System.out.println(
            "=== Final Inorder ==="
        );

        System.out.println(
            bst.inorder()
        );

        System.out.println();
        System.out.println(
            "=== Test Summary ==="
        );

        System.out.println(
            "PASS: " + passed
        );

        System.out.println(
            "FAIL: " + failed
        );

        System.out.println(
            "TOTAL: " + (passed + failed)
        );

        if (failed == 0) {
            System.out.println(
                "ALL TESTS PASSED"
            );
        } else {
            System.out.println(
                "SOME TESTS FAILED"
            );
        }
    }
}