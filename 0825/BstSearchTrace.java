public class BstSearchTrace {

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

    public boolean searchTrace(int target) {
        Node current = root;
        int comparisonCount = 0;

        System.out.println("Search target: " + target);

        while (current != null) {
            comparisonCount++;

            System.out.println("Current value: " + current.value);

            if (target == current.value) {
                System.out.println("Found: " + target);
                System.out.println("Comparison count: " + comparisonCount);
                return true;
            }

            if (target < current.value) {
                System.out.println("Direction: left");
                current = current.left;
            } else {
                System.out.println("Direction: right");
                current = current.right;
            }
        }

        System.out.println("Not found: " + target);
        System.out.println("Comparison count: " + comparisonCount);

        return false;
    }

    public static void main(String[] args) {

        BstSearchTrace tree = new BstSearchTrace();

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("=== Test 1: Root ===");
        tree.searchTrace(50);

        System.out.println();

        System.out.println("=== Test 2: Leaf ===");
        tree.searchTrace(20);

        System.out.println();

        System.out.println("=== Test 3: Internal Node ===");
        tree.searchTrace(70);

        System.out.println();

        System.out.println("=== Test 4: Missing Value ===");
        tree.searchTrace(65);
    }
}