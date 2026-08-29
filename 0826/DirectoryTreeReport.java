import java.util.ArrayList;
import java.util.List;

public class DirectoryTreeReport {

    static class Node {
        String name;
        boolean isFile;
        long size;
        List<Node> children;

        // 建立 file
        Node(String name, long size) {
            this.name = name;
            this.isFile = true;
            this.size = size;
            this.children = new ArrayList<>();
        }

        // 建立 directory
        Node(String name) {
            this.name = name;
            this.isFile = false;
            this.size = 0;
            this.children = new ArrayList<>();
        }

        void add(Node child) {
            if (!isFile) {
                children.add(child);
            }
        }
    }

    static class Report {
        int totalNodes;
        int fileCount;
        int directoryCount;
        int height;

        Node largestFile;
        long largestFileSize = -1;
    }

    // 使用 postorder 計算 directory 總容量
    static long calculateDirectorySize(Node node) {

        // file 直接回傳自己的容量
        if (node.isFile) {
            return node.size;
        }

        long totalSize = 0;

        // 先處理所有 child
        for (Node child : node.children) {
            totalSize += calculateDirectorySize(child);
        }

        // 最後處理目前 directory
        node.size = totalSize;

        System.out.println(
            "Directory: " + node.name +
            ", total size = " + totalSize
        );

        return totalSize;
    }

    static void collectReport(Node node, int level, Report report) {

        if (node == null) {
            return;
        }

        report.totalNodes++;

        if (node.isFile) {
            report.fileCount++;

            if (node.size > report.largestFileSize) {
                report.largestFileSize = node.size;
                report.largestFile = node;
            }
        } else {
            report.directoryCount++;
        }

        report.height = Math.max(report.height, level);

        for (Node child : node.children) {
            collectReport(child, level + 1, report);
        }
    }

    static void printReport(Node root) {

        if (root == null) {
            System.out.println("Empty tree");
            return;
        }

        System.out.println("=== Directory Size Report ===");

        long totalSize = calculateDirectorySize(root);

        Report report = new Report();
        collectReport(root, 1, report);

        System.out.println();
        System.out.println("=== File System Report ===");

        System.out.println("Total size      : " + totalSize);
        System.out.println("Total nodes     : " + report.totalNodes);
        System.out.println("File count      : " + report.fileCount);
        System.out.println("Directory count : " + report.directoryCount);
        System.out.println("Height          : " + report.height);

        if (report.largestFile != null) {
            System.out.println(
                "Largest file    : " +
                report.largestFile.name +
                " (" +
                report.largestFile.size +
                ")"
            );
        } else {
            System.out.println("Largest file    : none");
        }
    }

    public static void main(String[] args) {

        /*
         * 建立以下檔案系統：
         *
         * root
         * ├── documents
         * │   ├── homework.txt (120)
         * │   └── report.pdf   (800)
         * │
         * ├── pictures
         * │   ├── photo1.jpg   (1500)
         * │   └── photo2.jpg   (2000)
         * │
         * └── readme.txt       (50)
         */

        Node root = new Node("root");

        Node documents = new Node("documents");
        Node pictures = new Node("pictures");

        Node homework = new Node("homework.txt", 120);
        Node report = new Node("report.pdf", 800);

        Node photo1 = new Node("photo1.jpg", 1500);
        Node photo2 = new Node("photo2.jpg", 2000);

        Node readme = new Node("readme.txt", 50);

        documents.add(homework);
        documents.add(report);

        pictures.add(photo1);
        pictures.add(photo2);

        root.add(documents);
        root.add(pictures);
        root.add(readme);

        printReport(root);
    }
}