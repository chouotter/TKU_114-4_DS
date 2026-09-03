import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q11_BstHashDirectory {

    private static class Node {
        int id;
        Node left;
        Node right;

        Node(int id) {
            this.id = id;
        }
    }

    private Node root;
    private final Map<Integer, String> nameMap;
    private int size;

    public Q11_BstHashDirectory() {
        root = null;
        nameMap = new HashMap<>();
        size = 0;
    }

    public boolean add(int id, String name) {
        if (id <= 0 || name == null) {
            return false;
        }

        String normalizedName = name.trim();

        if (normalizedName.isEmpty()) {
            return false;
        }

        if (nameMap.containsKey(id)) {
            return false;
        }

        root = insert(root, id);
        nameMap.put(id, normalizedName);
        size++;

        return true;
    }

    private Node insert(Node node, int id) {
        if (node == null) {
            return new Node(id);
        }

        if (id < node.id) {
            node.left = insert(node.left, id);
        } else {
            node.right = insert(node.right, id);
        }

        return node;
    }

    public String findName(int id) {
        if (!contains(root, id)) {
            return null;
        }

        return nameMap.get(id);
    }

    private boolean contains(Node node, int id) {
        if (node == null) {
            return false;
        }

        if (id == node.id) {
            return true;
        }

        if (id < node.id) {
            return contains(node.left, id);
        }

        return contains(node.right, id);
    }

    public boolean remove(int id) {
        if (!nameMap.containsKey(id)) {
            return false;
        }

        root = removeNode(root, id);
        nameMap.remove(id);
        size--;

        return true;
    }

    private Node removeNode(Node node, int id) {
        if (node == null) {
            return null;
        }

        if (id < node.id) {
            node.left = removeNode(node.left, id);
        } else if (id > node.id) {
            node.right = removeNode(node.right, id);
        } else {

            if (node.left == null) {
                return node.right;
            }

            if (node.right == null) {
                return node.left;
            }

            Node successor = findMin(node.right);
            node.id = successor.id;
            node.right = removeNode(node.right, successor.id);
        }

        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    public List<Integer> idsBetween(int low, int high) {
        List<Integer> result = new ArrayList<>();

        if (low > high) {
            return result;
        }

        collectRange(root, low, high, result);

        return result;
    }

    private void collectRange(
            Node node,
            int low,
            int high,
            List<Integer> result) {

        if (node == null) {
            return;
        }

        if (node.id > low) {
            collectRange(node.left, low, high, result);
        }

        if (node.id >= low && node.id <= high) {
            result.add(node.id);
        }

        if (node.id < high) {
            collectRange(node.right, low, high, result);
        }
    }

    public int size() {
        return size;
    }
}