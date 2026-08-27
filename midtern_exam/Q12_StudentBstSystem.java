import java.util.ArrayList;
import java.util.List;

public class Q12_StudentBstSystem {

    public static class Student {
        private final int id;
        private final String name;
        private int score;

        public Student(int id, String name, int score) {
            if (id <= 0) {
                throw new IllegalArgumentException("Invalid id");
            }

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid name");
            }

            this.id = id;
            this.name = name.trim();
            this.score = limitScore(score);
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }

        private void setScore(int score) {
            this.score = limitScore(score);
        }

        private static int limitScore(int score) {
            if (score < 0) {
                return 0;
            }

            if (score > 100) {
                return 100;
            }

            return score;
        }

        @Override
        public String toString() {
            return id + "|" + name + "|" + score;
        }
    }

    private static class Node {
        Student student;
        Node left;
        Node right;

        Node(Student student) {
            this.student = student;
        }
    }

    private Node root;

    public boolean add(Student student) {
        if (student == null) {
            return false;
        }

        if (root == null) {
            root = new Node(student);
            return true;
        }

        Node current = root;

        while (true) {
            if (student.getId() < current.student.getId()) {

                if (current.left == null) {
                    current.left = new Node(student);
                    return true;
                }

                current = current.left;

            } else if (student.getId() > current.student.getId()) {

                if (current.right == null) {
                    current.right = new Node(student);
                    return true;
                }

                current = current.right;

            } else {
                return false;
            }
        }
    }

    public Student find(int id) {
        Node current = root;

        while (current != null) {
            if (id == current.student.getId()) {
                return current.student;
            }

            if (id < current.student.getId()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    public boolean updateScore(int id, int score) {
        Student student = find(id);

        if (student == null) {
            return false;
        }

        student.setScore(score);
        return true;
    }

    public boolean remove(int id) {
        if (find(id) == null) {
            return false;
        }

        root = removeNode(root, id);
        return true;
    }

    private Node removeNode(Node node, int id) {
        if (node == null) {
            return null;
        }

        if (id < node.student.getId()) {

            node.left = removeNode(node.left, id);

        } else if (id > node.student.getId()) {

            node.right = removeNode(node.right, id);

        } else {

            // 沒有左 child
            if (node.left == null) {
                return node.right;
            }

            // 沒有右 child
            if (node.right == null) {
                return node.left;
            }

            // 有兩個 child
            Node successor = findMinimum(node.right);

            node.student = successor.student;

            node.right = removeNode(
                    node.right,
                    successor.student.getId()
            );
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

    public List<Student> studentsBetween(int lowId, int highId) {
        List<Student> result = new ArrayList<>();

        if (lowId > highId) {
            return result;
        }

        studentsBetweenHelper(root, lowId, highId, result);

        return result;
    }

    private void studentsBetweenHelper(
            Node node,
            int lowId,
            int highId,
            List<Student> result) {

        if (node == null) {
            return;
        }

        int id = node.student.getId();

        if (id > lowId) {
            studentsBetweenHelper(
                    node.left,
                    lowId,
                    highId,
                    result
            );
        }

        if (id >= lowId && id <= highId) {
            result.add(node.student);
        }

        if (id < highId) {
            studentsBetweenHelper(
                    node.right,
                    lowId,
                    highId,
                    result
            );
        }
    }

    public List<Student> inorder() {
        List<Student> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(Node node, List<Student> result) {
        if (node == null) {
            return;
        }

        inorderHelper(node.left, result);
        result.add(node.student);
        inorderHelper(node.right, result);
    }
}