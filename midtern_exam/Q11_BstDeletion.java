import java.util.ArrayList;
import java.util.List;

public class Q11_BstDeletion {

    private static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;
    private int size;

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
                return false;
            }
        }
    }

    public boolean remove(int value) {
        if (!contains(value)) {
            return false;
        }

        root = removeNode(root, value);
        size--;
        return true;
    }

    private Node removeNode(Node node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.value) {
            node.left = removeNode(node.left, value);

        } else if (value > node.value) {
            node.right = removeNode(node.right, value);

        } else {

            // Case 1: 沒有左子樹
            if (node.left == null) {
                return node.right;
            }

            // Case 2: 沒有右子樹
            if (node.right == null) {
                return node.left;
            }

            // Case 3: 有兩個 child
            Node successor = findMinimum(node.right);

            node.value = successor.value;

            node.right = removeNode(node.right, successor.value);
        }

        return node;
    }

    private Node findMinimum(Node node) {
        Node current = node;

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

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

    public int size() {
        return size;
    }

    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(Node node, List<Integer> result) {
        if (node == null) {
            return;
        }

        inorderHelper(node.left, result);
        result.add(node.value);
        inorderHelper(node.right, result);
    }

    public boolean isValid() {
        return isValidHelper(root, null, null);
    }

    private boolean isValidHelper(Node node, Integer low, Integer high) {
        if (node == null) {
            return true;
        }

        if (low != null && node.value <= low) {
            return false;
        }

        if (high != null && node.value >= high) {
            return false;
        }

        return isValidHelper(node.left, low, node.value)
                && isValidHelper(node.right, node.value, high);
    }
}