public class StudentBstIndex {

    // 學生資料
    static class Student {
        int studentId;
        String name;
        String department;

        Student(int studentId, String name, String department) {
            this.studentId = studentId;
            this.name = name;
            this.department = department;
        }

        @Override
        public String toString() {
            return "Student{id=" + studentId
                    + ", name='" + name + '\''
                    + ", department='" + department + '\''
                    + "}";
        }
    }

    // BST Node 保存 Student
    static class Node {
        Student student;
        Node left;
        Node right;

        Node(Student student) {
            this.student = student;
        }
    }

    private Node root;
    private int size = 0;

    // =========================
    // Insert
    // =========================

    public boolean insert(Student student) {

        if (student == null) {
            return false;
        }

        if (root == null) {
            root = new Node(student);
            size++;
            return true;
        }

        Node current = root;

        while (true) {

            if (student.studentId < current.student.studentId) {

                if (current.left == null) {
                    current.left = new Node(student);
                    size++;
                    return true;
                }

                current = current.left;

            } else if (student.studentId > current.student.studentId) {

                if (current.right == null) {
                    current.right = new Node(student);
                    size++;
                    return true;
                }

                current = current.right;

            } else {

                // 重複 studentId 不得加入
                return false;
            }
        }
    }

    // =========================
    // Search
    // =========================

    public Student search(int studentId) {

        Node current = root;

        while (current != null) {

            if (studentId == current.student.studentId) {
                return current.student;
            }

            if (studentId < current.student.studentId) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    // =========================
    // Delete
    // =========================

    public boolean delete(int studentId) {

        if (search(studentId) == null) {
            return false;
        }

        root = deleteNode(root, studentId);
        size--;

        return true;
    }

    private Node deleteNode(Node current, int studentId) {

        if (current == null) {
            return null;
        }

        if (studentId < current.student.studentId) {

            current.left =
                    deleteNode(current.left, studentId);

        } else if (studentId > current.student.studentId) {

            current.right =
                    deleteNode(current.right, studentId);

        } else {

            // Case 1 + Case 2
            // 沒有左 child
            if (current.left == null) {
                return current.right;
            }

            // 沒有右 child
            if (current.right == null) {
                return current.left;
            }

            // Case 3
            // 左右都有 child
            Node successor = findMin(current.right);

            current.student = successor.student;

            current.right = deleteNode(
                    current.right,
                    successor.student.studentId
            );
        }

        return current;
    }

    // 找右子樹最小值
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
            System.out.println("(empty)");
            return;
        }

        inorder(root);
    }

    private void inorder(Node current) {

        if (current == null) {
            return;
        }

        inorder(current.left);

        System.out.println(current.student);

        inorder(current.right);
    }

    public int size() {
        return size;
    }

    // =========================
    // Main Test
    // =========================

    public static void main(String[] args) {

        StudentBstIndex index = new StudentBstIndex();

        System.out.println("=== Insert Students ===");

        System.out.println(index.insert(
                new Student(105, "Amy", "CS")));

        System.out.println(index.insert(
                new Student(102, "Bob", "EE")));

        System.out.println(index.insert(
                new Student(108, "Cindy", "CS")));

        System.out.println(index.insert(
                new Student(101, "David", "Math")));

        System.out.println(index.insert(
                new Student(104, "Eva", "Business")));

        System.out.println(index.insert(
                new Student(107, "Frank", "EE")));

        System.out.println(index.insert(
                new Student(110, "Grace", "CS")));


        System.out.println();
        System.out.println("=== Inorder Report ===");

        index.printInorder();

        System.out.println("Size: " + index.size());


        // Search
        System.out.println();
        System.out.println("=== Search ===");

        Student found = index.search(104);

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Student not found.");
        }


        // Missing
        System.out.println();
        System.out.println("=== Search Missing ===");

        found = index.search(999);

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Student 999 not found.");
        }


        // Duplicate
        System.out.println();
        System.out.println("=== Duplicate ID Test ===");

        boolean duplicateResult = index.insert(
                new Student(104, "Another Student", "CS")
        );

        System.out.println(
                "Insert duplicate 104: " + duplicateResult
        );

        System.out.println("Size: " + index.size());


        // Delete
        System.out.println();
        System.out.println("=== Delete Student 102 ===");

        boolean deleteResult = index.delete(102);

        System.out.println(
                "Delete result: " + deleteResult
        );

        System.out.println();

        System.out.println("=== After Delete ===");

        index.printInorder();

        System.out.println("Size: " + index.size());
    }
}