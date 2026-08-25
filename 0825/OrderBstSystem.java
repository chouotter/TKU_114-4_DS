public class OrderBstSystem {

    static class Order {
        int orderId;
        String customerName;
        int amount;

        Order(int orderId, String customerName, int amount) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.amount = amount;
        }

        @Override
        public String toString() {
            return "Order{id=" + orderId
                    + ", customer='" + customerName + '\''
                    + ", amount=" + amount
                    + "}";
        }
    }

    static class Node {
        Order order;
        Node left;
        Node right;

        Node(Order order) {
            this.order = order;
        }
    }

    private Node root;
    private int size = 0;

    // =========================
    // Add
    // =========================

    public boolean add(Order order) {

        if (order == null || order.amount < 0) {
            return false;
        }

        if (root == null) {
            root = new Node(order);
            size++;
            return true;
        }

        Node current = root;

        while (true) {

            if (order.orderId < current.order.orderId) {

                if (current.left == null) {
                    current.left = new Node(order);
                    size++;
                    return true;
                }

                current = current.left;

            } else if (order.orderId > current.order.orderId) {

                if (current.right == null) {
                    current.right = new Node(order);
                    size++;
                    return true;
                }

                current = current.right;

            } else {
                // orderId 不可重複
                return false;
            }
        }
    }

    // =========================
    // Find
    // =========================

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

    // =========================
    // Update Amount
    // =========================

    public boolean updateAmount(int orderId, int newAmount) {

        if (newAmount < 0) {
            return false;
        }

        // 先依 orderId 找到 Order object
        Order order = find(orderId);

        if (order == null) {
            return false;
        }

        order.amount = newAmount;

        return true;
    }

    // =========================
    // Cancel
    // =========================

    public boolean cancel(int orderId) {

        if (find(orderId) == null) {
            return false;
        }

        root = deleteNode(root, orderId);
        size--;

        return true;
    }

    private Node deleteNode(Node current, int orderId) {

        if (current == null) {
            return null;
        }

        if (orderId < current.order.orderId) {

            current.left =
                    deleteNode(current.left, orderId);

        } else if (orderId > current.order.orderId) {

            current.right =
                    deleteNode(current.right, orderId);

        } else {

            // 沒有左 child
            if (current.left == null) {
                return current.right;
            }

            // 沒有右 child
            if (current.right == null) {
                return current.left;
            }

            // 有兩個 children
            Node successor = findMin(current.right);

            current.order = successor.order;

            current.right = deleteNode(
                    current.right,
                    successor.order.orderId
            );
        }

        return current;
    }

    private Node findMin(Node current) {

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    // =========================
    // Inorder Report
    // =========================

    public void printAllOrders() {

        System.out.println("=== All Orders ===");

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

        System.out.println(current.order);

        inorder(current.right);
    }

    // =========================
    // Range Report
    // =========================

    public void printRange(int lowId, int highId) {

        System.out.println(
                "=== Order ID Range ["
                        + lowId + ", "
                        + highId + "] ==="
        );

        if (lowId > highId) {
            System.out.println(
                    "Invalid range: lowId > highId"
            );
            return;
        }

        printRange(root, lowId, highId);
    }

    private void printRange(
            Node current,
            int lowId,
            int highId) {

        if (current == null) {
            return;
        }

        int id = current.order.orderId;

        if (id > lowId) {
            printRange(
                    current.left,
                    lowId,
                    highId
            );
        }

        if (id >= lowId && id <= highId) {
            System.out.println(current.order);
        }

        if (id < highId) {
            printRange(
                    current.right,
                    lowId,
                    highId
            );
        }
    }

    // =========================
    // Summary
    // =========================

    public void printSummary() {

        System.out.println("=== Summary ===");

        System.out.println(
                "Order count: " + size
        );

        int total = totalAmount(root);

        System.out.println(
                "Total amount: " + total
        );

        if (size == 0) {
            System.out.println(
                    "Average amount: 0.00"
            );
        } else {

            double average =
                    (double) total / size;

            System.out.printf(
                    "Average amount: %.2f%n",
                    average
            );
        }
    }

    private int totalAmount(Node current) {

        if (current == null) {
            return 0;
        }

        return current.order.amount
                + totalAmount(current.left)
                + totalAmount(current.right);
    }

    public int size() {
        return size;
    }

    // =========================
    // Main Test
    // =========================

    public static void main(String[] args) {

        OrderBstSystem system =
                new OrderBstSystem();

        // =========================
        // Add
        // =========================

        System.out.println("=== Add Orders ===");

        System.out.println(system.add(
                new Order(105, "Amy", 1200)));

        System.out.println(system.add(
                new Order(102, "Bob", 800)));

        System.out.println(system.add(
                new Order(108, "Cindy", 2500)));

        System.out.println(system.add(
                new Order(101, "David", 600)));

        System.out.println(system.add(
                new Order(104, "Eva", 1500)));

        System.out.println(system.add(
                new Order(107, "Frank", 1800)));

        System.out.println(system.add(
                new Order(110, "Grace", 3000)));

        System.out.println();

        system.printAllOrders();

        // =========================
        // Find
        // =========================

        System.out.println();
        System.out.println("=== Find Order 104 ===");

        Order found = system.find(104);

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Order not found.");
        }

        // =========================
        // Find Missing
        // =========================

        System.out.println();
        System.out.println("=== Find Missing Order ===");

        found = system.find(999);

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Order 999 not found.");
        }

        // =========================
        // Duplicate
        // =========================

        System.out.println();
        System.out.println("=== Duplicate Test ===");

        boolean duplicateResult = system.add(
                new Order(104, "Another Customer", 5000)
        );

        System.out.println(
                "Add duplicate 104: "
                        + duplicateResult
        );

        // =========================
        // Update Amount
        // =========================

        System.out.println();
        System.out.println("=== Update Amount ===");

        boolean updateResult =
                system.updateAmount(104, 2000);

        System.out.println(
                "Update order 104: "
                        + updateResult
        );

        System.out.println(
                "After update: "
                        + system.find(104)
        );

        // =========================
        // Range Report
        // =========================

        System.out.println();

        system.printRange(102, 108);

        // =========================
        // Invalid Range
        // =========================

        System.out.println();

        system.printRange(108, 102);

        // =========================
        // Cancel
        // =========================

        System.out.println();
        System.out.println("=== Cancel Order 102 ===");

        boolean cancelResult =
                system.cancel(102);

        System.out.println(
                "Cancel result: "
                        + cancelResult
        );

        // =========================
        // Cancel Missing
        // =========================

        System.out.println();
        System.out.println("=== Cancel Missing ===");

        boolean missingCancel =
                system.cancel(999);

        System.out.println(
                "Cancel 999: "
                        + missingCancel
        );

        // =========================
        // Final Report
        // =========================

        System.out.println();

        system.printAllOrders();

        System.out.println();

        system.printSummary();
    }
}