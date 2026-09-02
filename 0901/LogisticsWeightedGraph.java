import java.util.HashMap;
import java.util.Map;

public class LogisticsWeightedGraph {

    // 起點 -> (終點 -> 成本)
    private Map<String, Map<String, Integer>> graph;

    public LogisticsWeightedGraph() {
        graph = new HashMap<>();
    }

    // 新增 vertex
    public boolean addVertex(String vertex) {

        if (graph.containsKey(vertex)) {
            return false;
        }

        graph.put(vertex, new HashMap<>());

        return true;
    }

    // 新增 edge
    public boolean addEdge(
            String from,
            String to,
            int weight) {

        // 拒絕負權重
        if (weight < 0) {
            return false;
        }

        // vertex 不存在
        if (!graph.containsKey(from)
                || !graph.containsKey(to)) {
            return false;
        }

        // 不允許自己連自己
        if (from.equals(to)) {
            return false;
        }

        // edge 已經存在
        if (graph.get(from).containsKey(to)) {
            return false;
        }

        graph.get(from).put(to, weight);

        return true;
    }

    // 更新 edge 的 weight
    public boolean updateEdge(
            String from,
            String to,
            int newWeight) {

        // 拒絕負權重
        if (newWeight < 0) {
            return false;
        }

        // vertex 不存在
        if (!graph.containsKey(from)
                || !graph.containsKey(to)) {
            return false;
        }

        // edge 不存在
        if (!graph.get(from).containsKey(to)) {
            return false;
        }

        graph.get(from).put(
            to,
            newWeight
        );

        return true;
    }

    // 移除 edge
    public boolean removeEdge(
            String from,
            String to) {

        // vertex 不存在
        if (!graph.containsKey(from)
                || !graph.containsKey(to)) {
            return false;
        }

        // edge 不存在
        if (!graph.get(from).containsKey(to)) {
            return false;
        }

        graph.get(from).remove(to);

        return true;
    }

    // 查詢 edge weight
    public Integer getWeight(
            String from,
            String to) {

        // vertex 不存在
        if (!graph.containsKey(from)
                || !graph.containsKey(to)) {
            return null;
        }

        return graph.get(from).get(to);
    }

    // 查詢某 vertex 的 outgoing edges
    public Map<String, Integer> getOutgoingEdges(
            String vertex) {

        if (!graph.containsKey(vertex)) {
            return new HashMap<>();
        }

        return new HashMap<>(
            graph.get(vertex)
        );
    }

    // 輸出完整 Graph
    public void printGraph() {

        System.out.println(
            "===== Logistics Weighted Graph ====="
        );

        for (Map.Entry<String,
                Map<String, Integer>> entry
                : graph.entrySet()) {

            String from = entry.getKey();

            System.out.println(
                from + " -> "
                + entry.getValue()
            );
        }
    }

    public static void main(String[] args) {

        LogisticsWeightedGraph network =
            new LogisticsWeightedGraph();

        // 新增物流中心
        network.addVertex("Taipei");
        network.addVertex("Taichung");
        network.addVertex("Kaohsiung");
        network.addVertex("Hualien");

        // 新增物流路線
        network.addEdge(
            "Taipei",
            "Taichung",
            200
        );

        network.addEdge(
            "Taipei",
            "Hualien",
            300
        );

        network.addEdge(
            "Taichung",
            "Kaohsiung",
            250
        );

        network.addEdge(
            "Taichung",
            "Hualien",
            400
        );

        network.addEdge(
            "Kaohsiung",
            "Hualien",
            500
        );

        System.out.println(
            "=== Original Graph ==="
        );

        network.printGraph();

        System.out.println();

        // 查詢
        System.out.println(
            "Taipei -> Taichung cost = "
            + network.getWeight(
                "Taipei",
                "Taichung"
            )
        );

        System.out.println();

        // 更新
        System.out.println(
            "=== Update Edge ==="
        );

        boolean updated =
            network.updateEdge(
                "Taipei",
                "Taichung",
                180
            );

        System.out.println(
            "Updated = " + updated
        );

        System.out.println(
            "New cost = "
            + network.getWeight(
                "Taipei",
                "Taichung"
            )
        );

        System.out.println();

        // 負權重測試
        System.out.println(
            "=== Negative Weight Test ==="
        );

        boolean negative =
            network.addEdge(
                "Hualien",
                "Taipei",
                -100
            );

        System.out.println(
            "Negative edge added = "
            + negative
        );

        System.out.println();

        // 不存在 vertex
        System.out.println(
            "=== Missing Vertex Test ==="
        );

        boolean missing =
            network.addEdge(
                "Taipei",
                "Tainan",
                100
            );

        System.out.println(
            "Missing vertex edge added = "
            + missing
        );

        System.out.println();

        // 移除
        System.out.println(
            "=== Remove Edge ==="
        );

        boolean removed =
            network.removeEdge(
                "Taichung",
                "Hualien"
            );

        System.out.println(
            "Removed = " + removed
        );

        System.out.println(
            "Taichung -> Hualien = "
            + network.getWeight(
                "Taichung",
                "Hualien"
            )
        );

        System.out.println();

        network.printGraph();
    }
}