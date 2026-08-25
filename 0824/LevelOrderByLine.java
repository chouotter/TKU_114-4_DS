import java.util.LinkedList;
import java.util.Queue;

public class LevelOrderByLine {

    static class TreeNode {
        char data;
        TreeNode left;
        TreeNode right;

        TreeNode(char data) {
            this.data = data;
        }
    }

    // 使用 Queue 進行 Level-order Traversal
    public static void printLevelOrder(TreeNode root) {

        // Empty tree
        if (root == null) {
            System.out.println("Empty tree");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int level = 1;

        while (!queue.isEmpty()) {

            // 目前 Queue 中的數量，就是這一層的 node 數量
            int levelSize = queue.size();

            System.out.print("Level " + level +
                    " (node count: " + levelSize + "): ");

            for (int i = 0; i < levelSize; i++) {

                TreeNode current = queue.poll();

                System.out.print(current.data + " ");

                // 下一層加入 Queue
                if (current.left != null) {
                    queue.offer(current.left);
                }

                if (current.right != null) {
                    queue.offer(current.right);
                }
            }

            System.out.println();
            level++;
        }
    }

    public static void main(String[] args) {

        /*
                  M
                /   \
               F     T
              / \   / \
             B   H R   Z
        */

        TreeNode root = new TreeNode('M');

        root.left = new TreeNode('F');
        root.right = new TreeNode('T');

        root.left.left = new TreeNode('B');
        root.left.right = new TreeNode('H');

        root.right.left = new TreeNode('R');
        root.right.right = new TreeNode('Z');

        // Normal tree
        System.out.println("=== Level Order ===");
        printLevelOrder(root);

        // Empty tree
        System.out.println();
        System.out.println("=== Empty Tree ===");
        printLevelOrder(null);
    }
}