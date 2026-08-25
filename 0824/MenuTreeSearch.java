public class MenuTreeSearch {

    static class MenuNode {
        String name;
        MenuNode left;
        MenuNode right;

        MenuNode(String name) {
            this.name = name;
        }
    }

    // 搜尋是否存在指定選單
    public static boolean contains(MenuNode root, String target) {
        if (root == null) {
            return false;
        }

        if (root.name.equals(target)) {
            return true;
        }

        return contains(root.left, target)
                || contains(root.right, target);
    }

    // 找出指定選單的深度
    // Root depth = 0
    // 找不到回傳 -1
    public static int findDepth(MenuNode root, String target) {
        if (root == null) {
            return -1;
        }

        if (root.name.equals(target)) {
            return 0;
        }

        int leftDepth = findDepth(root.left, target);

        if (leftDepth != -1) {
            return leftDepth + 1;
        }

        int rightDepth = findDepth(root.right, target);

        if (rightDepth != -1) {
            return rightDepth + 1;
        }

        return -1;
    }

    // 計算 leaf node 數量
    public static int countLeaves(MenuNode root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return countLeaves(root.left)
                + countLeaves(root.right);
    }

    // Preorder Display
    // Root -> Left -> Right
    public static void preorderDisplay(MenuNode root) {
        if (root == null) {
            return;
        }

        System.out.println(root.name);

        preorderDisplay(root.left);
        preorderDisplay(root.right);
    }

    public static void main(String[] args) {

        /*
                       Main Menu
                      /         \
                  Products     Settings
                  /     \       /     \
              Laptop   Phone  Account  About
        */

        MenuNode root = new MenuNode("Main Menu");

        root.left = new MenuNode("Products");
        root.right = new MenuNode("Settings");

        root.left.left = new MenuNode("Laptop");
        root.left.right = new MenuNode("Phone");

        root.right.left = new MenuNode("Account");
        root.right.right = new MenuNode("About");

        // Preorder
        System.out.println("=== Preorder Display ===");
        preorderDisplay(root);

        // contains
        System.out.println();
        System.out.println("=== Contains Test ===");
        System.out.println("Contains Phone: "
                + contains(root, "Phone"));

        System.out.println("Contains Help: "
                + contains(root, "Help"));

        // findDepth
        System.out.println();
        System.out.println("=== Depth Test ===");
        System.out.println("Depth of Main Menu: "
                + findDepth(root, "Main Menu"));

        System.out.println("Depth of Products: "
                + findDepth(root, "Products"));

        System.out.println("Depth of Phone: "
                + findDepth(root, "Phone"));

        System.out.println("Depth of Help: "
                + findDepth(root, "Help"));

        // countLeaves
        System.out.println();
        System.out.println("=== Leaf Count ===");
        System.out.println("Leaf count: "
                + countLeaves(root));
    }
}