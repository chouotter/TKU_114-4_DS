public class BstOperationAudit {

    // =========================
    // Node
    // =========================
    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    // =========================
    // BST
    // =========================
    static class BST {

        private Node root;
        private int size;

        // -------------------------
        // Add
        // -------------------------
        public boolean add(int value) {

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
                    // Duplicate
                    return false;
                }
            }
        }

        // -------------------------
        // Remove
        // -------------------------
        public boolean remove(int value) {

            if (!contains(value)) {
                return false;
            }

            root = removeRecursive(root, value);
            size--;

            return true;
        }

        private Node removeRecursive(Node node, int value) {

            if (node == null) {
                return null;
            }

            if (value < node.value) {

                node.left = removeRecursive(node.left, value);

            } else if (value > node.value) {

                node.right = removeRecursive(node.right, value);

            } else {

                // Case 1：
                // 沒有 left child
                if (node.left == null) {
                    return node.right;
                }

                // Case 2：
                // 沒有 right child
                if (node.right == null) {
                    return node.left;
                }

                // Case 3：
                // Two children
                Node successor = findMin(node.right);

                node.value = successor.value;

                node.right =
                        removeRecursive(node.right, successor.value);
            }

            return node;
        }

        private Node findMin(Node node) {

            while (node.left != null) {
                node = node.left;
            }

            return node;
        }

        // -------------------------
        // Search
        // -------------------------
        public boolean contains(int value) {

            Node current = root;

            while (current != null) {

                if (value < current.value) {
                    current = current.left;

                } else if (value > current.value) {
                    current = current.right;

                } else {
                    return true;
                }
            }

            return false;
        }

        // -------------------------
        // Size
        // -------------------------
        public int size() {
            return size;
        }

        // -------------------------
        // Height
        // -------------------------
        public int height() {
            return height(root);
        }

        private int height(Node node) {

            if (node == null) {
                return 0;
            }

            return 1 + Math.max(
                    height(node.left),
                    height(node.right)
            );
        }

        // -------------------------
        // Inorder
        // -------------------------
        public String inorder() {

            StringBuilder result = new StringBuilder();

            inorder(root, result);

            return result.toString().trim();
        }

        private void inorder(
                Node node,
                StringBuilder result) {

            if (node == null) {
                return;
            }

            inorder(node.left, result);

            result.append(node.value).append(" ");

            inorder(node.right, result);
        }

        // -------------------------
        // Validate BST
        // -------------------------
        public boolean isValid() {

            return isValid(
                    root,
                    Long.MIN_VALUE,
                    Long.MAX_VALUE
            );
        }

        private boolean isValid(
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

            return isValid(
                    node.left,
                    min,
                    node.value
            )
            &&
            isValid(
                    node.right,
                    node.value,
                    max
            );
        }
    }

    // =========================
    // Audit methods
    // =========================

    static void auditAdd(BST tree, int value) {

        boolean result = tree.add(value);

        System.out.println(
                "Operation : add(" + value + ")"
        );

        System.out.println(
                "Result    : " + result
        );

        printStatus(tree);
    }

    static void auditRemove(BST tree, int value) {

        boolean result = tree.remove(value);

        System.out.println(
                "Operation : remove(" + value + ")"
        );

        System.out.println(
                "Result    : " + result
        );

        printStatus(tree);
    }

    static void printStatus(BST tree) {

        System.out.println(
                "Inorder   : " + tree.inorder()
        );

        System.out.println(
                "Size      : " + tree.size()
        );

        System.out.println(
                "Height    : " + tree.height()
        );

        System.out.println(
                "Valid     : " + tree.isValid()
        );

        System.out.println(
                "-----------------------------"
        );
    }

    // =========================
    // Main
    // =========================

    public static void main(String[] args) {

        BST tree = new BST();

        // 建立 BST
        auditAdd(tree, 50);
        auditAdd(tree, 30);
        auditAdd(tree, 70);
        auditAdd(tree, 20);
        auditAdd(tree, 40);
        auditAdd(tree, 60);
        auditAdd(tree, 80);
        auditAdd(tree, 45);

        // Duplicate
        System.out.println("=== Duplicate Test ===");
        auditAdd(tree, 30);

        // Delete Case 1：Leaf
        System.out.println("=== Delete Leaf ===");
        auditRemove(tree, 20);

        // Delete Case 2：One Child
        // 40 目前只有 right child 45
        System.out.println("=== Delete One Child ===");
        auditRemove(tree, 40);

        // Delete Case 3：Two Children
        // 70 有 60 和 80
        System.out.println("=== Delete Two Children ===");
        auditRemove(tree, 70);

        // Missing
        System.out.println("=== Missing Test ===");
        auditRemove(tree, 999);
    }
}