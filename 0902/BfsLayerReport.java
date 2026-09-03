import java.util.*;

public class BfsLayerReport {

    public static int[] bfsLayer(List<List<Integer>> graph, int start) {
        int n = graph.size();

        int[] distance = new int[n];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();

        distance[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int next : graph.get(current)) {
                if (distance[next] == -1) {
                    distance[next] = distance[current] + 1;
                    queue.offer(next);
                }
            }
        }

        return distance;
    }

    public static void addEdge(List<List<Integer>> graph, int a, int b) {
        graph.get(a).add(b);
        graph.get(b).add(a);
    }

    public static void printReport(int[] distance, int start) {
        System.out.println("BFS Layer Report");
        System.out.println("Start vertex: " + start);

        for (int i = 0; i < distance.length; i++) {
            System.out.println(
                "vertex " + i + " -> distance = " + distance[i]
            );
        }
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

        int[] distance = bfsLayer(graph, start);

        printReport(distance, start);
    }
}