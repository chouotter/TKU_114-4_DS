import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Q07_AdjacencyListGraph {

    private final Map<String, Set<String>> graph;
    private int edgeCount;

    public Q07_AdjacencyListGraph() {
        graph = new LinkedHashMap<>();
        edgeCount = 0;
    }

    public boolean addVertex(String vertex) {
        if (vertex == null || graph.containsKey(vertex)) {
            return false;
        }

        graph.put(vertex, new LinkedHashSet<>());
        return true;
    }

    public boolean addEdge(String from, String to) {
        if (from == null || to == null) {
            return false;
        }

        if (!graph.containsKey(from) || !graph.containsKey(to)) {
            return false;
        }

        if (from.equals(to)) {
            return false;
        }

        Set<String> outgoing = graph.get(from);

        if (outgoing.contains(to)) {
            return false;
        }

        outgoing.add(to);
        edgeCount++;

        return true;
    }

    public boolean removeEdge(String from, String to) {
        if (from == null || to == null) {
            return false;
        }

        if (!graph.containsKey(from) || !graph.containsKey(to)) {
            return false;
        }

        if (graph.get(from).remove(to)) {
            edgeCount--;
            return true;
        }

        return false;
    }

    public List<String> outgoing(String vertex) {
        if (vertex == null || !graph.containsKey(vertex)) {
            return new ArrayList<>();
        }

        return new ArrayList<>(graph.get(vertex));
    }

    public int inDegree(String vertex) {
        if (vertex == null || !graph.containsKey(vertex)) {
            return 0;
        }

        int count = 0;

        for (Set<String> neighbors : graph.values()) {
            if (neighbors.contains(vertex)) {
                count++;
            }
        }

        return count;
    }

    public int edgeCount() {
        return edgeCount;
    }
}