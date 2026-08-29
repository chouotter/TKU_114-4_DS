public class TraversalSelector {

    // Expression Tree 的節點
    static class Node {
        String value;
        Node left;
        Node right;

        Node(String value) {
            this.value = value;
        }
    }

    // Preorder：Root → Left → Right
    // 對應 Prefix
    public static String preorder(Node node) {
        if (node == null) {
            return "";
        }

        String result = node.value;

        if (node.left != null) {
            result += " " + preorder(node.left);
        }

        if (node.right != null) {
            result += " " + preorder(node.right);
        }

        return result;
    }

    // Inorder：Left → Root → Right
    // 對應 Infix
    // 使用括號明確表示運算順序
    public static String inorder(Node node) {
        if (node == null) {
            return "";
        }

        // Leaf node 直接回傳數值
        if (node.left == null && node.right == null) {
            return node.value;
        }

        return "("
                + inorder(node.left)
                + " " + node.value + " "
                + inorder(node.right)
                + ")";
    }

    // Postorder：Left → Right → Root
    // 對應 Postfix
    public static String postorder(Node node) {
        if (node == null) {
            return "";
        }

        String result = "";

        if (node.left != null) {
            result += postorder(node.left) + " ";
        }

        if (node.right != null) {
            result += postorder(node.right) + " ";
        }

        result += node.value;

        return result;
    }

    public static void main(String[] args) {

        /*
                 *
                / \
               +   -
              / \ / \
             3  5 8  2
        */

        Node root = new Node("*");

        root.left = new Node("+");
        root.right = new Node("-");

        root.left.left = new Node("3");
        root.left.right = new Node("5");

        root.right.left = new Node("8");
        root.right.right = new Node("2");

        System.out.println("Expression Tree:");
        System.out.println("(3 + 5) * (8 - 2)");
        System.out.println();

        System.out.println("Prefix  : " + preorder(root));
        System.out.println("Infix   : " + inorder(root));
        System.out.println("Postfix : " + postorder(root));
    }
}