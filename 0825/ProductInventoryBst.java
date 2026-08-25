public class ProductInventoryBst {

    static class Product {
        int id;
        String name;
        int stock;

        Product(int id, String name, int stock) {
            this.id = id;
            this.name = name;
            this.stock = stock;
        }

        @Override
        public String toString() {
            return "Product{id=" + id
                    + ", name='" + name + '\''
                    + ", stock=" + stock
                    + "}";
        }
    }

    static class Node {
        Product product;
        Node left;
        Node right;

        Node(Product product) {
            this.product = product;
        }
    }

    private Node root;
    private int size = 0;

    // =========================
    // Add Product
    // =========================

    public boolean addProduct(Product product) {

        if (product == null || product.stock < 0) {
            return false;
        }

        if (root == null) {
            root = new Node(product);
            size++;
            return true;
        }

        Node current = root;

        while (true) {

            if (product.id < current.product.id) {

                if (current.left == null) {
                    current.left = new Node(product);
                    size++;
                    return true;
                }

                current = current.left;

            } else if (product.id > current.product.id) {

                if (current.right == null) {
                    current.right = new Node(product);
                    size++;
                    return true;
                }

                current = current.right;

            } else {
                // 重複 ID 不加入
                return false;
            }
        }
    }

    // =========================
    // Find Product
    // =========================

    public Product findProduct(int id) {

        Node current = root;

        while (current != null) {

            if (id == current.product.id) {
                return current.product;
            }

            if (id < current.product.id) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    // =========================
    // Restock
    // =========================

    public boolean restock(int id, int amount) {

        if (amount <= 0) {
            return false;
        }

        // 先依 ID 找 object
        Product product = findProduct(id);

        if (product == null) {
            return false;
        }

        product.stock += amount;

        return true;
    }

    // =========================
    // Reduce Stock
    // =========================

    public boolean reduceStock(int id, int amount) {

        if (amount <= 0) {
            return false;
        }

        // 先依 ID 找 object
        Product product = findProduct(id);

        if (product == null) {
            return false;
        }

        if (product.stock < amount) {
            return false;
        }

        product.stock -= amount;

        return true;
    }

    // =========================
    // Delete
    // =========================

    public boolean delete(int id) {

        // 先依 ID 找 object
        Product product = findProduct(id);

        if (product == null) {
            return false;
        }

        root = deleteNode(root, id);
        size--;

        return true;
    }

    private Node deleteNode(Node current, int id) {

        if (current == null) {
            return null;
        }

        if (id < current.product.id) {

            current.left = deleteNode(current.left, id);

        } else if (id > current.product.id) {

            current.right = deleteNode(current.right, id);

        } else {

            // 沒有左子樹
            if (current.left == null) {
                return current.right;
            }

            // 沒有右子樹
            if (current.right == null) {
                return current.left;
            }

            // 左右子樹都有
            Node successor = findMin(current.right);

            current.product = successor.product;

            current.right = deleteNode(
                    current.right,
                    successor.product.id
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

    public void printInorderReport() {

        System.out.println("=== Inventory Report ===");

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

        System.out.println(current.product);

        inorder(current.right);
    }

    public int size() {
        return size;
    }

    // =========================
    // Main
    // =========================

    public static void main(String[] args) {

        ProductInventoryBst inventory =
                new ProductInventoryBst();

        // 新增商品
        System.out.println("=== Add Products ===");

        System.out.println(inventory.addProduct(
                new Product(105, "Keyboard", 10)));

        System.out.println(inventory.addProduct(
                new Product(102, "Mouse", 20)));

        System.out.println(inventory.addProduct(
                new Product(108, "Monitor", 5)));

        System.out.println(inventory.addProduct(
                new Product(101, "USB Cable", 30)));

        System.out.println(inventory.addProduct(
                new Product(104, "Headset", 8)));

        System.out.println(inventory.addProduct(
                new Product(107, "Webcam", 6)));

        System.out.println(inventory.addProduct(
                new Product(110, "Speaker", 12)));

        System.out.println();

        inventory.printInorderReport();

        System.out.println("Size: " + inventory.size());


        // =========================
        // 查詢
        // =========================

        System.out.println();
        System.out.println("=== Find Product 104 ===");

        Product product = inventory.findProduct(104);

        if (product != null) {
            System.out.println("Found: " + product);
        } else {
            System.out.println("Product not found.");
        }


        // =========================
        // 補貨
        // =========================

        System.out.println();
        System.out.println("=== Restock 104 + 5 ===");

        boolean restockResult =
                inventory.restock(104, 5);

        System.out.println(
                "Restock result: " + restockResult
        );

        System.out.println(
                "After restock: "
                        + inventory.findProduct(104)
        );


        // =========================
        // 扣庫存
        // =========================

        System.out.println();
        System.out.println("=== Reduce Stock 102 - 3 ===");

        boolean reduceResult =
                inventory.reduceStock(102, 3);

        System.out.println(
                "Reduce result: " + reduceResult
        );

        System.out.println(
                "After reduce: "
                        + inventory.findProduct(102)
        );


        // =========================
        // 庫存不足
        // =========================

        System.out.println();
        System.out.println("=== Insufficient Stock Test ===");

        boolean insufficientResult =
                inventory.reduceStock(108, 100);

        System.out.println(
                "Reduce 100 from product 108: "
                        + insufficientResult
        );

        System.out.println(
                "Product 108: "
                        + inventory.findProduct(108)
        );


        // =========================
        // 找不到商品
        // =========================

        System.out.println();
        System.out.println("=== Missing Product Test ===");

        boolean missingResult =
                inventory.restock(999, 10);

        System.out.println(
                "Restock product 999: "
                        + missingResult
        );


        // =========================
        // Delete
        // =========================

        System.out.println();
        System.out.println("=== Delete Product 102 ===");

        boolean deleteResult =
                inventory.delete(102);

        System.out.println(
                "Delete result: " + deleteResult
        );


        // =========================
        // 最後報表
        // =========================

        System.out.println();

        inventory.printInorderReport();

        System.out.println(
                "Size: " + inventory.size()
        );
    }
}