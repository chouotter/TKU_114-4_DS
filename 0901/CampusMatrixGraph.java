import java.util.ArrayList;
import java.util.List;

public class CampusMatrixGraph {

    private String[] locations;
    private boolean[][] matrix;
    private int edgeCount;

    public CampusMatrixGraph(String[] locations) {
        this.locations = locations;
        this.matrix = new boolean[locations.length][locations.length];
        this.edgeCount = 0;
    }

    // 找地點的 index
    private int findIndex(String location) {
        for (int i = 0; i < locations.length; i++) {
            if (locations[i].equals(location)) {
                return i;
            }
        }

        return -1;
    }

    // 新增無向 edge
    public boolean addEdge(String first, String second) {

        int firstIndex = findIndex(first);
        int secondIndex = findIndex(second);

        if (firstIndex == -1 || secondIndex == -1) {
            return false;
        }

        // 不允許自己連自己
        if (firstIndex == secondIndex) {
            return false;
        }

        // 已經存在，不重複新增
        if (matrix[firstIndex][secondIndex]) {
            return false;
        }

        matrix[firstIndex][secondIndex] = true;
        matrix[secondIndex][firstIndex] = true;

        edgeCount++;

        return true;
    }

    // 移除 edge
    public boolean removeEdge(String first, String second) {

        int firstIndex = findIndex(first);
        int secondIndex = findIndex(second);

        if (firstIndex == -1 || secondIndex == -1) {
            return false;
        }

        // edge 不存在
        if (!matrix[firstIndex][secondIndex]) {
            return false;
        }

        matrix[firstIndex][secondIndex] = false;
        matrix[secondIndex][firstIndex] = false;

        edgeCount--;

        return true;
    }

    // 查詢 degree
    public int degree(String location) {

        int index = findIndex(location);

        if (index == -1) {
            return -1;
        }

        int degree = 0;

        for (int i = 0; i < locations.length; i++) {
            if (matrix[index][i]) {
                degree++;
            }
        }

        return degree;
    }

    // 查詢 neighbors
    public List<String> neighbors(String location) {

        List<String> result = new ArrayList<>();

        int index = findIndex(location);

        if (index == -1) {
            return result;
        }

        for (int i = 0; i < locations.length; i++) {
            if (matrix[index][i]) {
                result.add(locations[i]);
            }
        }

        return result;
    }

    // 查詢 edge 數量
    public int getEdgeCount() {
        return edgeCount;
    }

    // 印出 adjacency matrix
    public void printMatrix() {

        System.out.print("        ");

        for (String location : locations) {
            System.out.printf("%-10s", location);
        }

        System.out.println();

        for (int i = 0; i < locations.length; i++) {

            System.out.printf("%-8s", locations[i]);

            for (int j = 0; j < locations.length; j++) {
                System.out.printf(
                    "%-10d",
                    matrix[i][j] ? 1 : 0
                );
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        String[] locations = {
            "Library",
            "Dorm",
            "Gym",
            "Cafe",
            "Lab"
        };

        CampusMatrixGraph graph =
            new CampusMatrixGraph(locations);

        // 新增 edge
        graph.addEdge("Library", "Dorm");
        graph.addEdge("Library", "Cafe");
        graph.addEdge("Library", "Lab");
        graph.addEdge("Dorm", "Gym");
        graph.addEdge("Gym", "Cafe");

        System.out.println("=== Graph ===");
        graph.printMatrix();

        System.out.println();

        System.out.println(
            "Library degree = " + graph.degree("Library")
        );

        System.out.println(
            "Library neighbors = " + graph.neighbors("Library")
        );

        System.out.println(
            "Edge count = " + graph.getEdgeCount()
        );

        System.out.println();

        // 測試重複 edge
        System.out.println("=== Duplicate Edge Test ===");

        boolean added =
            graph.addEdge("Library", "Dorm");

        System.out.println("Added = " + added);
        System.out.println(
            "Edge count = " + graph.getEdgeCount()
        );

        System.out.println();

        // 測試移除 edge
        System.out.println("=== Remove Edge ===");

        graph.removeEdge("Library", "Dorm");

        System.out.println(
            "Library neighbors = " + graph.neighbors("Library")
        );

        System.out.println(
            "Edge count = " + graph.getEdgeCount()
        );

        System.out.println();

        graph.printMatrix();
    }
}