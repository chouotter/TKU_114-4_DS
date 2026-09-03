import java.util.*;

public class IterativeDfsTrace {

    public static void addEdge(List<List<Integer>> graph, int a, int b) {
        graph.get(a).add(b);
        graph.get(b).add(a);
    }

    public static void printTrace(
            String action,
            int vertex,
            Deque<Integer> stack,
            boolean[] visited) {

        System.out.println(
            action + " " + vertex
            + " | Stack = " + stack
            + " | visited = " + Arrays.toString(visited)
        );
    }

    public static void iterativeDfs(
            List<List<Integer>> graph,
            int start) {

        boolean[] visited = new boolean[graph.size()];
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(start);
        printTrace("push", start, stack, visited);

        while (!stack.isEmpty()) {

            int current = stack.pop();
            printTrace("pop ", current, stack, visited);

            if (visited[current]) {
                continue;
            }

            visited[current] = true;

            // 反向加入，讓編號較小的 vertex 優先被處理
            List<Integer> neighbors = graph.get(current);

            for (int i = neighbors.size() - 1; i >= 0; i--) {

                int next = neighbors.get(i);

                if (!visited[next]) {
                    stack.push(next);
                    printTrace("push", next, stack, visited);
                }
            }
        }

        System.out.println();
        System.out.println(
            "Final visited = " + Arrays.toString(visited)
        );
    }

    public static void main(String[] args) {

        int vertexCount = 7;

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertexCount; i++) {
            graph.add(new ArrayList<>());
        }

        addEdge(graph, 0, 1);
        addEdge(graph, 0, 2);
        addEdge(graph, 1, 3);
        addEdge(graph, 1, 4);
        addEdge(graph, 2, 5);
        addEdge(graph, 4, 6);

        int start = 0;

        System.out.println("Iterative DFS Trace");
        System.out.println("Start vertex: " + start);
        System.out.println();

        iterativeDfs(graph, start);
    }
}