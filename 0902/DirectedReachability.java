import java.util.*;

public class DirectedReachability {

    public static void addEdge(
            List<List<Integer>> graph,
            int from,
            int to) {

        graph.get(from).add(to);
    }

    public static boolean isReachable(
            List<List<Integer>> graph,
            int from,
            int to) {

        if (from == to) {
            return true;
        }

        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[from] = true;
        queue.offer(from);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            for (int next : graph.get(current)) {

                if (next == to) {
                    return true;
                }

                if (!visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }

        return false;
    }

    public static void query(
            List<List<Integer>> graph,
            int from,
            int to) {

        boolean result = isReachable(graph, from, to);

        System.out.println(
            "from " + from
            + " to " + to
            + " -> reachable = " + result
        );
    }

    public static void main(String[] args) {

        int vertexCount = 7;

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertexCount; i++) {
            graph.add(new ArrayList<>());
        }

        // Directed edges
        addEdge(graph, 0, 1);
        addEdge(graph, 0, 2);
        addEdge(graph, 1, 3);
        addEdge(graph, 1, 4);
        addEdge(graph, 2, 5);
        addEdge(graph, 4, 6);

        System.out.println("Directed Reachability Report");
        System.out.println();

        query(graph, 0, 6);
        query(graph, 0, 5);
        query(graph, 1, 6);
        query(graph, 2, 6);
        query(graph, 6, 0);
        query(graph, 3, 3);
    }
}