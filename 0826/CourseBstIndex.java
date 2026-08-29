import java.util.ArrayList;
import java.util.List;

public class CourseBstIndex {

    // =========================
    // Course
    // =========================
    static class Course {
        String courseCode;
        String name;
        int credit;

        Course(String courseCode, String name, int credit) {
            this.courseCode = courseCode;
            this.name = name;
            this.credit = credit;
        }

        @Override
        public String toString() {
            return courseCode + " | " + name + " | credit=" + credit;
        }
    }

    // =========================
    // BST Node
    // =========================
    static class Node {
        Course course;
        Node left;
        Node right;

        Node(Course course) {
            this.course = course;
        }
    }

    // =========================
    // BST
    // =========================
    static class CourseBst {
        Node root;

        // ---------- add ----------
        public boolean add(String courseCode, String name, int credit) {

            if (!validCredit(credit)) {
                System.out.println(
                    "Add failed: credit must be between 1 and 6."
                );
                return false;
            }

            Course course = new Course(courseCode, name, credit);

            if (root == null) {
                root = new Node(course);
                return true;
            }

            Node current = root;

            while (true) {

                int compare =
                    courseCode.compareTo(current.course.courseCode);

                // duplicate
                if (compare == 0) {
                    System.out.println(
                        "Add failed: duplicate course code " + courseCode
                    );
                    return false;
                }

                if (compare < 0) {

                    if (current.left == null) {
                        current.left = new Node(course);
                        return true;
                    }

                    current = current.left;

                } else {

                    if (current.right == null) {
                        current.right = new Node(course);
                        return true;
                    }

                    current = current.right;
                }
            }
        }

        // ---------- find ----------
        public Course find(String courseCode) {

            Node current = root;

            while (current != null) {

                int compare =
                    courseCode.compareTo(current.course.courseCode);

                if (compare == 0) {
                    return current.course;
                }

                if (compare < 0) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }

            return null;
        }

        // ---------- updateCredit ----------
        public boolean updateCredit(String courseCode, int newCredit) {

            if (!validCredit(newCredit)) {
                System.out.println(
                    "Update failed: credit must be between 1 and 6."
                );
                return false;
            }

            Course course = find(courseCode);

            if (course == null) {
                return false;
            }

            course.credit = newCredit;

            return true;
        }

        // ---------- remove ----------
        public boolean remove(String courseCode) {

            if (find(courseCode) == null) {
                return false;
            }

            root = removeRecursive(root, courseCode);

            return true;
        }

        private Node removeRecursive(Node node, String courseCode) {

            if (node == null) {
                return null;
            }

            int compare =
                courseCode.compareTo(node.course.courseCode);

            if (compare < 0) {

                node.left =
                    removeRecursive(node.left, courseCode);

            } else if (compare > 0) {

                node.right =
                    removeRecursive(node.right, courseCode);

            } else {

                // Case 1：沒有左子樹
                if (node.left == null) {
                    return node.right;
                }

                // Case 2：沒有右子樹
                if (node.right == null) {
                    return node.left;
                }

                // Case 3：有兩個 children
                Node successor = findMin(node.right);

                node.course = successor.course;

                node.right =
                    removeRecursive(
                        node.right,
                        successor.course.courseCode
                    );
            }

            return node;
        }

        // 找右子樹最小值
        private Node findMin(Node node) {

            Node current = node;

            while (current.left != null) {
                current = current.left;
            }

            return current;
        }

        // ---------- range query ----------
        public List<Course> rangeQuery(
                String low,
                String high) {

            List<Course> result = new ArrayList<>();

            rangeRecursive(root, low, high, result);

            return result;
        }

        private void rangeRecursive(
                Node node,
                String low,
                String high,
                List<Course> result) {

            if (node == null) {
                return;
            }

            String code = node.course.courseCode;

            // 如果目前 code 比 low 大
            // 左邊還可能有符合資料
            if (code.compareTo(low) > 0) {
                rangeRecursive(
                    node.left,
                    low,
                    high,
                    result
                );
            }

            // low <= code <= high
            if (code.compareTo(low) >= 0 &&
                code.compareTo(high) <= 0) {

                result.add(node.course);
            }

            // 如果目前 code 比 high 小
            // 右邊還可能有符合資料
            if (code.compareTo(high) < 0) {
                rangeRecursive(
                    node.right,
                    low,
                    high,
                    result
                );
            }
        }

        // ---------- inorder report ----------
        public void printSortedReport() {

            System.out.println("=== Sorted Course Report ===");

            if (root == null) {
                System.out.println("Empty");
                return;
            }

            inorder(root);
        }

        private void inorder(Node node) {

            if (node == null) {
                return;
            }

            inorder(node.left);

            System.out.println(node.course);

            inorder(node.right);
        }

        // ---------- credit validation ----------
        private boolean validCredit(int credit) {
            return credit >= 1 && credit <= 6;
        }
    }

    // =========================
    // main
    // =========================
    public static void main(String[] args) {

        CourseBst bst = new CourseBst();

        System.out.println("=== Add Test ===");

        System.out.println(
            "Add CS200: " +
            bst.add("CS200", "Data Structures", 3)
        );

        System.out.println(
            "Add CS100: " +
            bst.add("CS100", "Programming", 3)
        );

        System.out.println(
            "Add CS300: " +
            bst.add("CS300", "Algorithms", 3)
        );

        System.out.println(
            "Add CS150: " +
            bst.add("CS150", "Java Programming", 2)
        );

        System.out.println(
            "Add CS250: " +
            bst.add("CS250", "Database", 3)
        );

        // 測試 duplicate
        System.out.println(
            "Duplicate CS200: " +
            bst.add("CS200", "Duplicate Course", 4)
        );

        // 測試非法 credit
        System.out.println(
            "Invalid credit: " +
            bst.add("CS400", "Invalid Course", 7)
        );

        System.out.println();

        // =========================
        // find
        // =========================
        System.out.println("=== Find Test ===");

        Course found = bst.find("CS150");

        System.out.println(
            "Find CS150: " +
            (found != null ? found : "Not found")
        );

        found = bst.find("CS999");

        System.out.println(
            "Find CS999: " +
            (found != null ? found : "Not found")
        );

        System.out.println();

        // =========================
        // update credit
        // =========================
        System.out.println("=== Update Credit Test ===");

        System.out.println(
            "Update CS150 -> 4: " +
            bst.updateCredit("CS150", 4)
        );

        System.out.println(
            "CS150 after update: " +
            bst.find("CS150")
        );

        System.out.println(
            "Invalid update -> 8: " +
            bst.updateCredit("CS150", 8)
        );

        System.out.println();

        // =========================
        // sorted report
        // =========================
        bst.printSortedReport();

        System.out.println();

        // =========================
        // range query
        // =========================
        System.out.println(
            "=== Range Query CS150 ~ CS280 ==="
        );

        List<Course> range =
            bst.rangeQuery("CS150", "CS280");

        for (Course course : range) {
            System.out.println(course);
        }

        System.out.println();

        // =========================
        // remove
        // =========================
        System.out.println("=== Remove Test ===");

        System.out.println(
            "Remove CS100: " +
            bst.remove("CS100")
        );

        System.out.println(
            "Remove missing CS999: " +
            bst.remove("CS999")
        );

        System.out.println();

        bst.printSortedReport();
    }
}