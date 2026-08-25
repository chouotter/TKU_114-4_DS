public class BstRangeReport {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node current, int value) {
        if (current == null) {
            return new Node(value);
        }

        if (value < current.value) {
            current.left = insert(current.left, value);
        } else if (value > current.value) {
            current.right = insert(current.right, value);
        }

        return current;
    }

    public Integer min() {
        if (root == null) {
            return null;
        }

        Node current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.value;
    }

    public Integer max() {
        if (root == null) {
            return null;
        }

        Node current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.value;
    }

    public void printRange(int low, int high) {
        System.out.print("Range [" + low + ", " + high + "]: ");

        if (low > high) {
            System.out.println("Invalid range (low > high)");
            return;
        }

        printRange(root, low, high);
        System.out.println();
    }

    private void printRange(Node current, int low, int high) {
        if (current == null) {
            return;
        }

        // 左邊可能還有符合範圍的值
        if (current.value > low) {
            printRange(current.left, low, high);
        }

        // 包含 low 與 high
        if (current.value >= low && current.value <= high) {
            System.out.print(current.value + " ");
        }

        // 右邊可能還有符合範圍的值
        if (current.value < high) {
            printRange(current.right, low, high);
        }
    }

    public static void main(String[] args) {

        BstRangeReport tree = new BstRangeReport();

        int[] values = {
            50, 30, 70, 20, 40, 60, 80
        };

        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("Minimum: " + tree.min());
        System.out.println("Maximum: " + tree.max());

        System.out.println();

        tree.printRange(30, 70);
        tree.printRange(20, 40);
        tree.printRange(50, 50);
        tree.printRange(70, 30);
    }
}