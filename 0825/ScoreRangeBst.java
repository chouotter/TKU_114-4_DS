public class ScoreRangeBst {

    static class StudentScore {
        int studentId;
        String name;
        int score;

        StudentScore(int studentId, String name, int score) {
            this.studentId = studentId;
            this.name = name;
            this.score = score;
        }

        @Override
        public String toString() {
            return "StudentScore{id=" + studentId
                    + ", name='" + name + '\''
                    + ", score=" + score
                    + "}";
        }
    }

    static class Node {
        StudentScore data;
        Node left;
        Node right;

        Node(StudentScore data) {
            this.data = data;
        }
    }

    private Node root;
    private int size = 0;

    // =========================
    // 複合 Key 比較
    // score 優先，studentId 次之
    // =========================

    private int compare(StudentScore a, StudentScore b) {

        if (a.score < b.score) {
            return -1;
        }

        if (a.score > b.score) {
            return 1;
        }

        if (a.studentId < b.studentId) {
            return -1;
        }

        if (a.studentId > b.studentId) {
            return 1;
        }

        return 0;
    }

    // =========================
    // Insert
    // =========================

    public boolean insert(StudentScore data) {

        if (data == null) {
            return false;
        }

        if (data.score < 0 || data.score > 100) {
            return false;
        }

        if (root == null) {
            root = new Node(data);
            size++;
            return true;
        }

        Node current = root;

        while (true) {

            int result = compare(data, current.data);

            if (result < 0) {

                if (current.left == null) {
                    current.left = new Node(data);
                    size++;
                    return true;
                }

                current = current.left;

            } else if (result > 0) {

                if (current.right == null) {
                    current.right = new Node(data);
                    size++;
                    return true;
                }

                current = current.right;

            } else {

                // score 與 studentId 都相同
                return false;
            }
        }
    }

    // =========================
    // Inorder
    // =========================

    public void printInorder() {

        System.out.println("=== All Scores ===");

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

        System.out.println(current.data);

        inorder(current.right);
    }

    // =========================
    // Range Query
    // =========================

    public void printRange(int low, int high) {

        System.out.println(
                "=== Score Range [" + low + ", " + high + "] ==="
        );

        if (low > high) {
            System.out.println("Invalid range: low > high");
            return;
        }

        printRange(root, low, high);
    }

    private void printRange(Node current, int low, int high) {

        if (current == null) {
            return;
        }

        int score = current.data.score;

        // 如果目前分數 >= low，
        // 左邊仍可能有符合範圍的資料
        if (score >= low) {
            printRange(current.left, low, high);
        }

        // 包含 low 與 high
        if (score >= low && score <= high) {
            System.out.println(current.data);
        }

        // 如果目前分數 <= high，
        // 右邊仍可能有符合範圍的資料
        if (score <= high) {
            printRange(current.right, low, high);
        }
    }

    public int size() {
        return size;
    }

    // =========================
    // Main Test
    // =========================

    public static void main(String[] args) {

        ScoreRangeBst tree = new ScoreRangeBst();

        System.out.println("=== Insert ===");

        System.out.println(tree.insert(
                new StudentScore(105, "Amy", 85)));

        System.out.println(tree.insert(
                new StudentScore(102, "Bob", 70)));

        System.out.println(tree.insert(
                new StudentScore(108, "Cindy", 90)));

        System.out.println(tree.insert(
                new StudentScore(101, "David", 60)));

        System.out.println(tree.insert(
                new StudentScore(104, "Eva", 85)));

        System.out.println(tree.insert(
                new StudentScore(107, "Frank", 90)));

        System.out.println(tree.insert(
                new StudentScore(110, "Grace", 75)));

        System.out.println(tree.insert(
                new StudentScore(103, "Helen", 85)));

        System.out.println();

        tree.printInorder();

        System.out.println("Size: " + tree.size());

        // =========================
        // 同分測試
        // =========================

        System.out.println();
        System.out.println("=== Same Score Test ===");

        System.out.println("Score 85 students:");
        tree.printRange(85, 85);

        // =========================
        // 範圍測試
        // =========================

        System.out.println();

        tree.printRange(70, 90);

        // =========================
        // 邊界測試
        // =========================

        System.out.println();

        tree.printRange(60, 75);

        // =========================
        // 錯誤範圍
        // =========================

        System.out.println();

        tree.printRange(90, 70);

        // =========================
        // 重複複合 Key
        // =========================

        System.out.println();
        System.out.println("=== Duplicate Composite Key ===");

        boolean result = tree.insert(
                new StudentScore(104, "Another Eva", 85)
        );

        System.out.println(
                "Insert score=85, id=104 again: " + result
        );

        System.out.println("Size: " + tree.size());
    }
}