public class ThreeTraversalPractice {

    static class TreeNode {
        char data;
        TreeNode left;
        TreeNode right;

        TreeNode(char data) {
            this.data = data;
        }
    }

    // Preorder: Root -> Left -> Right
    public static void preorder(TreeNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Inorder: Left -> Root -> Right
    public static void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Postorder: Left -> Right -> Root
    public static void postorder(TreeNode root) {
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {

        // 建立 M(F(B,null),T(R,Z))
        //
        //          M
        //        /   \
        //       F     T
        //      /     / \
        //     B     R   Z

        TreeNode root = new TreeNode('M');

        root.left = new TreeNode('F');
        root.right = new TreeNode('T');

        root.left.left = new TreeNode('B');

        root.right.left = new TreeNode('R');
        root.right.right = new TreeNode('Z');

        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();

        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();

        System.out.print("Postorder: ");
        postorder(root);
        System.out.println();

        // 測試 null
        System.out.println();
        System.out.println("=== Null Tree Test ===");

        System.out.print("Preorder: ");
        preorder(null);
        System.out.println();

        System.out.print("Inorder: ");
        inorder(null);
        System.out.println();

        System.out.print("Postorder: ");
        postorder(null);
        System.out.println();
    }
}