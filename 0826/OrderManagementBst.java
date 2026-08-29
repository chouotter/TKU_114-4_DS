import java.util.ArrayList;
import java.util.List;

public class OrderManagementBst {

    // =========================
    // Order
    // =========================
    static class Order {
        int orderId;
        String customer;
        double amount;
        String status;

        Order(int orderId, String customer, double amount) {
            this.orderId = orderId;
            this.customer = customer;
            this.amount = amount;

            // 新訂單預設狀態
            this.status = "NEW";
        }

        @Override
        public String toString() {
            return "Order ID: " + orderId
                    + " | Customer: " + customer
                    + " | Amount: " + amount
                    + " | Status: " + status;
        }
    }

    // =========================
    // Node
    // =========================
    static class Node {
        Order order;
        Node left;
        Node right;

        Node(Order order) {
            this.order = order;
        }
    }

    // =========================
    // Order BST
    // =========================
    static class OrderBst {

        Node root;

        // =====================
        // add
        // =====================
        public boolean add(
                int orderId,
                String customer,
                double amount) {

            // amount 不得為負數
            if (amount < 0) {
                System.out.println(
                    "Add failed: amount cannot be negative."
                );
                return false;
            }

            Order order =
                new Order(
                    orderId,
                    customer,
                    amount
                );

            if (root == null) {
                root = new Node(order);
                return true;
            }

            Node current = root;

            while (true) {

                // duplicate
                if (orderId == current.order.orderId) {
                    System.out.println(
                        "Add failed: duplicate order ID."
                    );
                    return false;
                }

                if (orderId < current.order.orderId) {

                    if (current.left == null) {
                        current.left =
                            new Node(order);

                        return true;
                    }

                    current = current.left;

                } else {

                    if (current.right == null) {
                        current.right =
                            new Node(order);

                        return true;
                    }

                    current = current.right;
                }
            }
        }

        // =====================
        // find
        // =====================
        public Order find(int orderId) {

            Node current = root;

            while (current != null) {

                if (orderId == current.order.orderId) {
                    return current.order;
                }

                if (orderId < current.order.orderId) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }

            return null;
        }

        // =====================
        // updateStatus
        // =====================
        public boolean updateStatus(
                int orderId,
                String newStatus) {

            Order order = find(orderId);

            if (order == null) {
                return false;
            }

            if (newStatus == null ||
                newStatus.trim().isEmpty()) {

                return false;
            }

            order.status =
                newStatus.toUpperCase();

            return true;
        }

        // =====================
        // cancel
        // =====================
        public boolean cancel(int orderId) {

            Order order = find(orderId);

            if (order == null) {
                return false;
            }

            // 已取消就不能重複取消
            if (order.status.equals("CANCELLED")) {
                return false;
            }

            order.status = "CANCELLED";

            return true;
        }

        // =====================
        // remove
        // =====================
        public boolean remove(int orderId) {

            Order order = find(orderId);

            // 找不到
            if (order == null) {
                return false;
            }

            // 只有 CANCELLED 可以刪除
            if (!order.status.equals("CANCELLED")) {

                System.out.println(
                    "Remove failed: only CANCELLED orders can be removed."
                );

                return false;
            }

            root =
                removeRecursive(
                    root,
                    orderId
                );

            return true;
        }

        private Node removeRecursive(
                Node node,
                int orderId) {

            if (node == null) {
                return null;
            }

            if (orderId < node.order.orderId) {

                node.left =
                    removeRecursive(
                        node.left,
                        orderId
                    );

            } else if (
                orderId > node.order.orderId) {

                node.right =
                    removeRecursive(
                        node.right,
                        orderId
                    );

            } else {

                // Case 1:
                // 沒有左 child
                if (node.left == null) {
                    return node.right;
                }

                // Case 2:
                // 沒有右 child
                if (node.right == null) {
                    return node.left;
                }

                // Case 3:
                // 有兩個 children
                Node successor =
                    findMin(node.right);

                node.order =
                    successor.order;

                node.right =
                    removeRecursive(
                        node.right,
                        successor.order.orderId
                    );
            }

            return node;
        }

        // =====================
        // 找右子樹最小值
        // =====================
        private Node findMin(Node node) {

            Node current = node;

            while (current.left != null) {
                current = current.left;
            }

            return current;
        }

        // =====================
        // ID Range Report
        // =====================
        public List<Order> rangeReport(
                int low,
                int high) {

            List<Order> result =
                new ArrayList<>();

            rangeRecursive(
                root,
                low,
                high,
                result
            );

            return result;
        }

        private void rangeRecursive(
                Node node,
                int low,
                int high,
                List<Order> result) {

            if (node == null) {
                return;
            }

            // 左邊可能有符合資料
            if (node.order.orderId > low) {

                rangeRecursive(
                    node.left,
                    low,
                    high,
                    result
                );
            }

            // low <= orderId <= high
            if (node.order.orderId >= low &&
                node.order.orderId <= high) {

                result.add(node.order);
            }

            // 右邊可能有符合資料
            if (node.order.orderId < high) {

                rangeRecursive(
                    node.right,
                    low,
                    high,
                    result
                );
            }
        }

        // =====================
        // Total Amount
        // =====================
        public double totalAmount() {
            return totalAmount(root);
        }

        private double totalAmount(Node node) {

            if (node == null) {
                return 0;
            }

            return node.order.amount
                    + totalAmount(node.left)
                    + totalAmount(node.right);
        }

        // =====================
        // Inorder Report
        // =====================
        public void printReport() {

            System.out.println(
                "=== Order Report ==="
            );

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

            System.out.println(node.order);

            inorder(node.right);
        }
    }

    // =========================
    // main
    // =========================
    public static void main(String[] args) {

        OrderBst orders =
            new OrderBst();

        // =====================
        // Add Test
        // =====================

        System.out.println(
            "=== Add Test ==="
        );

        System.out.println(
            "Add 300: " +
            orders.add(
                300,
                "Alice",
                1500
            )
        );

        System.out.println(
            "Add 100: " +
            orders.add(
                100,
                "Bob",
                800
            )
        );

        System.out.println(
            "Add 500: " +
            orders.add(
                500,
                "Carol",
                2200
            )
        );

        System.out.println(
            "Add 200: " +
            orders.add(
                200,
                "David",
                1200
            )
        );

        System.out.println(
            "Add 400: " +
            orders.add(
                400,
                "Eva",
                950
            )
        );

        // duplicate
        System.out.println(
            "Duplicate 300: " +
            orders.add(
                300,
                "Duplicate",
                999
            )
        );

        // negative amount
        System.out.println(
            "Negative amount: " +
            orders.add(
                600,
                "Frank",
                -100
            )
        );

        System.out.println();

        // =====================
        // Find Test
        // =====================

        System.out.println(
            "=== Find Test ==="
        );

        Order found =
            orders.find(200);

        System.out.println(
            "Find 200: " +
            (found != null
                ? found
                : "Not found")
        );

        found =
            orders.find(999);

        System.out.println(
            "Find 999: " +
            (found != null
                ? found
                : "Not found")
        );

        System.out.println();

        // =====================
        // Update Status
        // =====================

        System.out.println(
            "=== Update Status Test ==="
        );

        System.out.println(
            "Update 200 -> PROCESSING: " +
            orders.updateStatus(
                200,
                "PROCESSING"
            )
        );

        System.out.println(
            orders.find(200)
        );

        System.out.println();

        // =====================
        // Remove before cancel
        // =====================

        System.out.println(
            "=== Remove Active Order ==="
        );

        System.out.println(
            "Remove 200: " +
            orders.remove(200)
        );

        System.out.println();

        // =====================
        // Cancel
        // =====================

        System.out.println(
            "=== Cancel Test ==="
        );

        System.out.println(
            "Cancel 200: " +
            orders.cancel(200)
        );

        System.out.println(
            "Order 200: " +
            orders.find(200)
        );

        System.out.println(
            "Cancel 200 again: " +
            orders.cancel(200)
        );

        System.out.println();

        // =====================
        // Remove cancelled
        // =====================

        System.out.println(
            "=== Remove Cancelled Order ==="
        );

        System.out.println(
            "Remove 200: " +
            orders.remove(200)
        );

        System.out.println(
            "Find 200 after remove: " +
            orders.find(200)
        );

        System.out.println();

        // =====================
        // Range Report
        // =====================

        System.out.println(
            "=== ID Range 100 ~ 400 ==="
        );

        List<Order> range =
            orders.rangeReport(
                100,
                400
            );

        for (Order order : range) {
            System.out.println(order);
        }

        System.out.println();

        // =====================
        // Total Amount
        // =====================

        System.out.println(
            "=== Total Amount ==="
        );

        System.out.println(
            "Total amount: " +
            orders.totalAmount()
        );

        System.out.println();

        // =====================
        // Sorted Report
        // =====================

        orders.printReport();
    }
}