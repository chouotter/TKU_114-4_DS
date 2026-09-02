import java.util.ArrayList;
import java.util.List;

public class MetroMatrixGraph {

    private String[] stations;
    private boolean[][] matrix;
    private int edgeCount;

    public MetroMatrixGraph(String[] stations) {
        this.stations = stations;
        this.matrix =
            new boolean[stations.length][stations.length];
        this.edgeCount = 0;
    }

    // 找出站點的 index
    private int findIndex(String station) {

        for (int i = 0; i < stations.length; i++) {

            if (stations[i].equals(station)) {
                return i;
            }
        }

        return -1;
    }

    // 新增無向 edge
    public boolean addEdge(
            String first,
            String second) {

        int firstIndex = findIndex(first);
        int secondIndex = findIndex(second);

        // 站點不存在
        if (firstIndex == -1
                || secondIndex == -1) {
            return false;
        }

        // 不允許自己連自己
        if (firstIndex == secondIndex) {
            return false;
        }

        // 已經存在，不能重複新增
        if (matrix[firstIndex][secondIndex]) {
            return false;
        }

        // 無向圖，所以兩個方向都要設定
        matrix[firstIndex][secondIndex] = true;
        matrix[secondIndex][firstIndex] = true;

        edgeCount++;

        return true;
    }

    // 查詢鄰站
    public List<String> neighbors(String station) {

        List<String> result = new ArrayList<>();

        int index = findIndex(station);

        if (index == -1) {
            return result;
        }

        for (int i = 0; i < stations.length; i++) {

            if (matrix[index][i]) {
                result.add(stations[i]);
            }
        }

        return result;
    }

    // 查詢 degree
    public int degree(String station) {

        int index = findIndex(station);

        if (index == -1) {
            return -1;
        }

        int count = 0;

        for (int i = 0; i < stations.length; i++) {

            if (matrix[index][i]) {
                count++;
            }
        }

        return count;
    }

    // 查詢 edge 數量
    public int getEdgeCount() {
        return edgeCount;
    }

    // 輸出 Matrix Report
    public void printMatrixReport() {

        System.out.println(
            "===== Metro Matrix Report ====="
        );

        System.out.print("        ");

        for (String station : stations) {
            System.out.printf(
                "%-10s",
                station
            );
        }

        System.out.println();

        for (int i = 0;
             i < stations.length;
             i++) {

            System.out.printf(
                "%-8s",
                stations[i]
            );

            for (int j = 0;
                 j < stations.length;
                 j++) {

                System.out.printf(
                    "%-10d",
                    matrix[i][j] ? 1 : 0
                );
            }

            System.out.println();
        }

        System.out.println();

        System.out.println(
            "Edge Count = " + edgeCount
        );
    }

    // 輸出所有站點資訊
    public void printStationReport() {

        System.out.println(
            "===== Station Report ====="
        );

        for (String station : stations) {

            System.out.println(
                station
                + " -> neighbors: "
                + neighbors(station)
                + ", degree: "
                + degree(station)
            );
        }
    }

    public static void main(String[] args) {

        String[] stations = {
            "Taipei",
            "Zhongshan",
            "Shuanglian",
            "Minquan",
            "Yuanshan"
        };

        MetroMatrixGraph metro =
            new MetroMatrixGraph(stations);

        // 建立捷運連線
        metro.addEdge(
            "Taipei",
            "Zhongshan"
        );

        metro.addEdge(
            "Zhongshan",
            "Shuanglian"
        );

        metro.addEdge(
            "Shuanglian",
            "Minquan"
        );

        metro.addEdge(
            "Minquan",
            "Yuanshan"
        );

        // 額外連線
        metro.addEdge(
            "Taipei",
            "Shuanglian"
        );

        metro.printStationReport();

        System.out.println();

        metro.printMatrixReport();

        System.out.println();

        // 單獨查詢
        System.out.println(
            "Taipei neighbors = "
            + metro.neighbors("Taipei")
        );

        System.out.println(
            "Taipei degree = "
            + metro.degree("Taipei")
        );

        System.out.println(
            "Zhongshan degree = "
            + metro.degree("Zhongshan")
        );

        System.out.println(
            "Edge count = "
            + metro.getEdgeCount()
        );

        System.out.println();

        // 測試重複 edge
        boolean duplicate =
            metro.addEdge(
                "Taipei",
                "Zhongshan"
            );

        System.out.println(
            "Duplicate edge added = "
            + duplicate
        );

        System.out.println(
            "Edge count after duplicate = "
            + metro.getEdgeCount()
        );
    }
}