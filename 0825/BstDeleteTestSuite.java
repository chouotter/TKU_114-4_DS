public class BstDeleteTestSuite {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    static class BST {
        private Node root;
        private int size = 0;

        // =========================
        // Insert
        // =========================

        public boolean insert(int value) {

            if (root == null) {
                root = new Node(value);
                size++;
                return true;
            }

            Node current = root;

            while (true) {

                if (value < current.value) {

                    if (current.left == null) {
                        current.left = new Node(value);
                        size++;
                        return true;
                    }

                    current = current.left;

                } else if (value > current.value) {

                    if (current.right == null) {
                        current.right = new Node(value);
                        size++;
                        return true;
                    }

                    current = current.right;

                } else {
                    return false;
                }
            }
        }

        // =========================
        // Search
        // =========================

        public boolean contains(int value) {

            Node current = root;

            while (current != null) {

                if (value == current.value) {
                    return true;
                }

                if (value < current.value) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }

            return false;
        }

        // =========================
        // Delete
        // =========================

        public boolean delete(int value) {

            if (!contains(value)) {
                return false;
            }

            root = deleteNode(root, value);
            size--;

            return true;
        }

        private Node deleteNode(Node current, int value) {

            if (current == null) {
                return null;
            }

            if (value < current.value) {

                current.left =
                        deleteNode(current.left, value);

            } else if (value > current.value) {

                current.right =
                        deleteNode(current.right, value);

            } else {

                // 沒有左 child
                if (current.left == null) {
                    return current.right;
                }

                // 沒有右 child
                if (current.right == null) {
                    return current.left;
                }

                // 有兩個 children
                Node successor = findMin(current.right);

                current.value = successor.value;

                current.right =
                        deleteNode(
                                current.right,
                                successor.value
                        );
            }

            return current;
        }

        private Node findMin(Node current) {

            while (current.left != null) {
                current = current.left;
            }

            return current;
        }

        // =========================
        // Inorder
        // =========================

        public void printInorder() {

            if (root == null) {
                System.out.print("(empty)");
            } else {
                inorder(root);
            }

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

        public int size() {
            return size;
        }

        public boolean isEmpty() {
            return root == null;
        }

        // =========================
        // Validation
        // =========================

        public boolean isValid() {
            return isValid(
                    root,
                    Long.MIN_VALUE,
                    Long.MAX_VALUE
            );
        }

        private boolean isValid(
                Node current,
                long min,
                long max) {

            if (current == null) {
                return true;
            }

            if (current.value <= min
                    || current.value >= max) {
                return false;
            }

            return isValid(
                    current.left,
                    min,
                    current.value
            ) && isValid(
                    current.right,
                    current.value,
                    max
            );
        }
    }

    // =========================
    // 測試輸出
    // =========================

    static void printState(BST tree) {

        System.out.print("Inorder: ");
        tree.printInorder();

        System.out.println(
                "Size: " + tree.size()
        );

        System.out.println(
                "Valid: " + tree.isValid()
        );
    }

    public static void main(String[] args) {

        // =====================================
        // Test 1：Empty Tree
        // =====================================

        System.out.println(
                "=== Test 1: Delete From Empty Tree ==="
        );

        BST tree1 = new BST();

        boolean result1 = tree1.delete(50);

        System.out.println(
                "Delete 50: " + result1
        );

        printState(tree1);

        System.out.println();


        // =====================================
        // Test 2：Missing Value
        // =====================================

        System.out.println(
                "=== Test 2: Delete Missing Value ==="
        );

        BST tree2 = new BST();

        tree2.insert(50);
        tree2.insert(30);
        tree2.insert(70);

        boolean result2 = tree2.delete(100);

        System.out.println(
                "Delete 100: " + result2
        );

        printState(tree2);

        System.out.println();


        // =====================================
        // Test 3：Single Root
        // =====================================

        System.out.println(
                "=== Test 3: Delete Single Root ==="
        );

        BST tree3 = new BST();

        tree3.insert(50);

        boolean result3 = tree3.delete(50);

        System.out.println(
                "Delete 50: " + result3
        );

        printState(tree3);

        System.out.println(
                "Empty: " + tree3.isEmpty()
        );

        System.out.println();


        // =====================================
        // Test 4：Root With One Child
        // =====================================

        System.out.println(
                "=== Test 4: Root With One Child ==="
        );

        BST tree4 = new BST();

        tree4.insert(50);
        tree4.insert(30);

        System.out.println("Before:");
        printState(tree4);

        boolean result4 = tree4.delete(50);

        System.out.println(
                "Delete root 50: " + result4
        );

        System.out.println("After:");
        printState(tree4);

        System.out.println();


        // =====================================
        // Test 5：Root With Two Children
        // =====================================

        System.out.println(
                "=== Test 5: Root With Two Children ==="
        );

        BST tree5 = new BST();

        tree5.insert(50);
        tree5.insert(30);
        tree5.insert(70);
        tree5.insert(20);
        tree5.insert(40);
        tree5.insert(60);
        tree5.insert(80);

        System.out.println("Before:");
        printState(tree5);

        boolean result5 = tree5.delete(50);

        System.out.println(
                "Delete root 50: " + result5
        );

        System.out.println("After:");
        printState(tree5);

        System.out.println();


        // =====================================
        // Test 6：Delete Until Empty
        // =====================================

        System.out.println(
                "=== Test 6: Delete Until Empty ==="
        );

        BST tree6 = new BST();

        int[] values = {
                50, 30, 70, 20, 40, 60, 80
        };

        for (int value : values) {
            tree6.insert(value);
        }

        System.out.println("Original:");
        printState(tree6);

        System.out.println();

        int[] deleteOrder = {
                20, 30, 40, 60, 80, 70, 50
        };

        for (int value : deleteOrder) {

            boolean result = tree6.delete(value);

            System.out.println(
                    "Delete " + value
                            + ": " + result
            );

            printState(tree6);

            System.out.println();
        }

        System.out.println(
                "Final empty: " + tree6.isEmpty()
        );
    }
}