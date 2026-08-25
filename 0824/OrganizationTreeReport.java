import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class OrganizationTreeReport {

    static class OrgNode {
        String name;
        OrgNode left;
        OrgNode right;

        OrgNode(String name) {
            this.name = name;
        }
    }

    // ========================================
    // 1. findParent
    // 找不到或 root 本身沒有 parent -> null
    // ========================================
    public static OrgNode findParent(OrgNode root, String target) {
        if (root == null || target == null) {
            return null;
        }

        if ((root.left != null && root.left.name.equals(target))
                || (root.right != null && root.right.name.equals(target))) {
            return root;
        }

        OrgNode leftResult = findParent(root.left, target);

        if (leftResult != null) {
            return leftResult;
        }

        return findParent(root.right, target);
    }


    // ========================================
    // 2. findDepth
    // Root depth = 0
    // 找不到 -> -1
    // ========================================
    public static int findDepth(OrgNode root, String target) {
        if (root == null || target == null) {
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


    // ========================================
    // 3. pathFromRoot
    // 找不到 -> empty List
    // ========================================
    public static List<String> pathFromRoot(
            OrgNode root, String target) {

        List<String> path = new ArrayList<>();

        if (root == null || target == null) {
            return path;
        }

        findPathHelper(root, target, path);

        return path;
    }

    private static boolean findPathHelper(
            OrgNode root,
            String target,
            List<String> path) {

        if (root == null) {
            return false;
        }

        // 先把目前節點加入路徑
        path.add(root.name);

        // 找到了
        if (root.name.equals(target)) {
            return true;
        }

        // 搜尋左右子樹
        if (findPathHelper(root.left, target, path)
                || findPathHelper(root.right, target, path)) {
            return true;
        }

        // 這條路找不到，要退回上一層
        path.remove(path.size() - 1);

        return false;
    }


    // ========================================
    // 4. printByLevel
    // Queue + BFS
    // ========================================
    public static void printByLevel(OrgNode root) {

        if (root == null) {
            System.out.println("Empty organization");
            return;
        }

        Queue<OrgNode> queue = new LinkedList<>();
        queue.offer(root);

        int level = 0;

        while (!queue.isEmpty()) {

            int levelSize = queue.size();

            System.out.print("Level " + level + ": ");

            for (int i = 0; i < levelSize; i++) {

                OrgNode current = queue.poll();

                System.out.print(current.name);

                if (i < levelSize - 1) {
                    System.out.print(", ");
                }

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


    // ========================================
    // Main Test
    // ========================================
    public static void main(String[] args) {

        /*
                           Company
                         /         \
                       IT           Sales
                      /  \          /   \
               Development Support Local International
        */

        OrgNode root = new OrgNode("Company");

        root.left = new OrgNode("IT");
        root.right = new OrgNode("Sales");

        root.left.left = new OrgNode("Development");
        root.left.right = new OrgNode("Support");

        root.right.left = new OrgNode("Local");
        root.right.right = new OrgNode("International");


        // =========================
        // Level-order
        // =========================

        System.out.println("=== Organization By Level ===");
        printByLevel(root);


        // =========================
        // findParent
        // =========================

        System.out.println();
        System.out.println("=== Parent Test ===");

        OrgNode parent = findParent(root, "Development");

        if (parent != null) {
            System.out.println(
                    "Parent of Development: " + parent.name);
        } else {
            System.out.println(
                    "Parent of Development: not found");
        }


        // =========================
        // findDepth
        // =========================

        System.out.println();
        System.out.println("=== Depth Test ===");

        System.out.println(
                "Depth of Company: "
                        + findDepth(root, "Company"));

        System.out.println(
                "Depth of IT: "
                        + findDepth(root, "IT"));

        System.out.println(
                "Depth of Development: "
                        + findDepth(root, "Development"));

        System.out.println(
                "Depth of Unknown: "
                        + findDepth(root, "Unknown"));


        // =========================
        // pathFromRoot
        // =========================

        System.out.println();
        System.out.println("=== Path Test ===");

        System.out.println(
                "Path to Development: "
                        + pathFromRoot(root, "Development"));

        System.out.println(
                "Path to International: "
                        + pathFromRoot(root, "International"));

        System.out.println(
                "Path to Unknown: "
                        + pathFromRoot(root, "Unknown"));


        // =========================
        // Empty Tree
        // =========================

        System.out.println();
        System.out.println("=== Empty Tree Test ===");

        OrgNode emptyTree = null;

        System.out.println(
                "Parent: "
                        + findParent(emptyTree, "IT"));

        System.out.println(
                "Depth: "
                        + findDepth(emptyTree, "IT"));

        System.out.println(
                "Path: "
                        + pathFromRoot(emptyTree, "IT"));

        printByLevel(emptyTree);
    }
}