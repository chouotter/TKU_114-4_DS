public class BstDuplicateCounter {

    static class Node {
        int key;
        int count;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
            this.count = 1;
        }
    }

    private Node root;

    public void insert(int key) {
        root = insert(root, key);
    }

    private Node insert(Node current, int key) {

        if (current == null) {
            return new Node(key);
        }

        if (key < current.key) {
            current.left = insert(current.left, key);
        } else if (key > current.key) {
            current.right = insert(current.right, key);
        } else {
            // 相同 key 不建立新的 Node
            current.count++;
        }

        return current;
    }

    public void printInorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node current) {

        if (current == null) {
            return;
        }

        inorder(current.left);

        System.out.print(current.key + "(" + current.count + ") ");

        inorder(current.right);
    }

    public static void main(String[] args) {

        BstDuplicateCounter tree = new BstDuplicateCounter();

        int[] values = {
            50, 30, 70, 20, 40, 60, 80,
            30, 50, 30, 70, 70
        };

        System.out.println("Insert values:");

        for (int value : values) {
            System.out.print(value + " ");
            tree.insert(value);
        }

        System.out.println();
        System.out.println();

        System.out.println("Inorder result:");
        tree.printInorder();
    }
}