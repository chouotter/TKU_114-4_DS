public class FolderSizeTree {

    static class FolderNode {
        String name;
        int ownSize;
        FolderNode left;
        FolderNode right;

        FolderNode(String name, int ownSize) {
            this.name = name;
            this.ownSize = ownSize;
        }
    }

    // 用來記錄最大 subtree
    static FolderNode maxFolder;
    static int maxSubtreeSize;


    // =========================
    // Postorder 計算 subtree size
    // Left -> Right -> Root
    // =========================
    public static int calculateSubtreeSize(FolderNode root) {
        if (root == null) {
            return 0;
        }

        int leftSize = calculateSubtreeSize(root.left);
        int rightSize = calculateSubtreeSize(root.right);

        int totalSize = root.ownSize + leftSize + rightSize;

        // 更新最大 subtree
        if (maxFolder == null || totalSize > maxSubtreeSize) {
            maxFolder = root;
            maxSubtreeSize = totalSize;
        }

        return totalSize;
    }


    // =========================
    // 輸出 leaf folder
    // =========================
    public static void printLeafFolders(FolderNode root) {
        if (root == null) {
            return;
        }

        // 沒有左右 child 就是 leaf
        if (root.left == null && root.right == null) {
            System.out.println(
                    root.name + " (own size: " + root.ownSize + ")"
            );
            return;
        }

        printLeafFolders(root.left);
        printLeafFolders(root.right);
    }


    // =========================
    // Main
    // =========================
    public static void main(String[] args) {

        /*
                         Root(10)
                        /        \
                  Documents(20)   Media(30)
                   /      \       /      \
              Work(50) School(40) Music(60) Videos(100)
        */

        FolderNode root = new FolderNode("Root", 10);

        root.left = new FolderNode("Documents", 20);
        root.right = new FolderNode("Media", 30);

        root.left.left = new FolderNode("Work", 50);
        root.left.right = new FolderNode("School", 40);

        root.right.left = new FolderNode("Music", 60);
        root.right.right = new FolderNode("Videos", 100);


        // 重設最大 subtree 資料
        maxFolder = null;
        maxSubtreeSize = 0;

        // Postorder 計算
        int totalSize = calculateSubtreeSize(root);


        System.out.println("=== Folder Size Report ===");

        System.out.println("Total size: " + totalSize);

        System.out.println(
                "Largest subtree: "
                        + maxFolder.name
                        + " (" + maxSubtreeSize + ")"
        );

        System.out.println();
        System.out.println("=== Leaf Folders ===");

        printLeafFolders(root);
    }
}