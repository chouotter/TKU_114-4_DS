public class BstDeleteCases {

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

    // 新增
    public void insert(int value) {
        if (root == null) {
            root = new Node(value);
            size++;
            return;
        }

        Node current = root;

        while (true) {
            if (value < current.value) {
                if (current.left == null) {
                    current.left = new Node(value);
                    size++;
                    return;
                }
                current = current.left;

            } else if (value > current.value) {
                if (current.right == null) {
                    current.right = new Node(value);
                    size++;
                    return;
                }
                current = current.right;

            } else {
                // 不加入重複值
                return;
            }
        }
    }

    // 刪除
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
            current.left = deleteNode(current.left, value);

        } else if (value > current.value) {
            current.right = deleteNode(current.right, value);

        } else {

            // Case 1: leaf
            if (current.left == null && current.right == null) {
                return null;
            }

            // Case 2: only right child
            if (current.left == null) {
                return current.right;
            }

            // Case 2: only left child
            if (current.right == null) {
                return current.left;
            }

            // Case 3: two children
            Node successor = findMin(current.right);

            current.value = successor.value;

            current.right =
                    deleteNode(current.right, successor.value);
        }

        return current;
    }

    private Node findMin(Node current) {
        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    // 搜尋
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

    // BST Validation
    public boolean isValid() {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValid(Node current, long min, long max) {

        if (current == null) {
            return true;
        }

        if (current.value <= min || current.value >= max) {
            return false;
        }

        return isValid(current.left, min, current.value)
                && isValid(current.right, current.value, max);
    }

    public int size() {
        return size;
    }

    // 顯示報告
    public void printReport() {
        System.out.print("Inorder: ");
        printInorder();

        System.out.println("Size: " + size());
        System.out.println("Valid: " + isValid());
    }

    public static void main(String[] args) {

        BstDeleteCases tree = new BstDeleteCases();

        int[] values = {
            50, 30, 70,
            20, 40, 60, 80,
            65
        };

        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("=== Original Tree ===");
        tree.printReport();

        System.out.println();

        // Case 1: Leaf
        System.out.println("=== Delete Leaf: 20 ===");
        tree.delete(20);
        tree.printReport();

        System.out.println();

        // Case 2: Single Child
        System.out.println("=== Delete Single-Child Node: 60 ===");
        tree.delete(60);
        tree.printReport();

        System.out.println();

        // Case 3: Two Children
        System.out.println("=== Delete Two-Child Node: 70 ===");
        tree.delete(70);
        tree.printReport();
    }
}