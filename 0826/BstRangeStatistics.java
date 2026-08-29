import java.util.ArrayList;
import java.util.List;

public class BstRangeStatistics {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    static class BST {

        private Node root;

        // =========================
        // Add
        // =========================
        public boolean add(int value) {
            if (root == null) {
                root = new Node(value);
                return true;
            }

            Node current = root;

            while (true) {
                if (value < current.value) {

                    if (current.left == null) {
                        current.left = new Node(value);
                        return true;
                    }

                    current = current.left;

                } else if (value > current.value) {

                    if (current.right == null) {
                        current.right = new Node(value);
                        return true;
                    }

                    current = current.right;

                } else {
                    // Duplicate
                    return false;
                }
            }
        }

        // =========================
        // valuesBetween
        // =========================
        public List<Integer> valuesBetween(int low, int high) {

            List<Integer> result = new ArrayList<>();

            if (low > high) {
                return result;
            }

            valuesBetween(root, low, high, result);

            return result;
        }

        private void valuesBetween(
                Node node,
                int low,
                int high,
                List<Integer> result) {

            if (node == null) {
                return;
            }

            // 如果目前值 > low，
            // 左邊才可能還有符合範圍的值
            if (node.value > low) {
                valuesBetween(
                        node.left,
                        low,
                        high,
                        result
                );
            }

            // Current node 在範圍內
            if (node.value >= low &&
                node.value <= high) {

                result.add(node.value);
            }

            // 如果目前值 < high，
            // 右邊才可能還有符合範圍的值
            if (node.value < high) {
                valuesBetween(
                        node.right,
                        low,
                        high,
                        result
                );
            }
        }

        // =========================
        // countBetween
        // =========================
        public int countBetween(int low, int high) {

            if (low > high) {
                return 0;
            }

            return countBetween(root, low, high);
        }

        private int countBetween(
                Node node,
                int low,
                int high) {

            if (node == null) {
                return 0;
            }

            // 太小：左邊一定更小
            // 直接剪掉左子樹
            if (node.value < low) {
                return countBetween(
                        node.right,
                        low,
                        high
                );
            }

            // 太大：右邊一定更大
            // 直接剪掉右子樹
            if (node.value > high) {
                return countBetween(
                        node.left,
                        low,
                        high
                );
            }

            // node.value 在範圍內
            return 1
                    + countBetween(
                        node.left,
                        low,
                        high
                    )
                    + countBetween(
                        node.right,
                        low,
                        high
                    );
        }

        // =========================
        // sumBetween
        // =========================
        public int sumBetween(int low, int high) {

            if (low > high) {
                return 0;
            }

            return sumBetween(root, low, high);
        }

        private int sumBetween(
                Node node,
                int low,
                int high) {

            if (node == null) {
                return 0;
            }

            // 太小
            if (node.value < low) {

                return sumBetween(
                        node.right,
                        low,
                        high
                );
            }

            // 太大
            if (node.value > high) {

                return sumBetween(
                        node.left,
                        low,
                        high
                );
            }

            // 在範圍內
            return node.value
                    + sumBetween(
                        node.left,
                        low,
                        high
                    )
                    + sumBetween(
                        node.right,
                        low,
                        high
                    );
        }
    }

    // =========================
    // Test
    // =========================
    public static void test(
            BST tree,
            int low,
            int high) {

        System.out.println(
                "Range: [" + low + ", " + high + "]"
        );

        System.out.println(
                "Values: " +
                tree.valuesBetween(low, high)
        );

        System.out.println(
                "Count : " +
                tree.countBetween(low, high)
        );

        System.out.println(
                "Sum   : " +
                tree.sumBetween(low, high)
        );

        System.out.println(
                "-----------------------------"
        );
    }

    public static void main(String[] args) {

        BST tree = new BST();

        tree.add(50);
        tree.add(30);
        tree.add(70);
        tree.add(20);
        tree.add(40);
        tree.add(60);
        tree.add(80);

        // 一般範圍
        test(tree, 40, 70);

        // 只有一個值
        test(tree, 50, 50);

        // 空範圍：沒有任何資料符合
        test(tree, 90, 100);

        // low > high
        test(tree, 70, 30);
    }
}