import java.util.*;

public class NetworkComponents {

    public static void addEdge(
            List<List<Integer>> graph,
            int a,
            int b) {

        graph.get(a).add(b);
        graph.get(b).add(a);
    }

    public static List<Integer> bfsComponent(
            List<List<Integer>> graph,
            int start,
            boolean[] visited) {

        List<Integer> component = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {

            int current = queue.poll();
            component.add(current);

            for (int next : graph.get(current)) {

                if (!visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }

        return component;
    }

    public static void printComponents(
            List<List<Integer>> graph) {

        boolean[] visited = new boolean[graph.size()];

        int componentCount = 0;
        List<Integer> largestComponent = new ArrayList<>();

        System.out.println("Network Components Report");
        System.out.println();

        for (int vertex = 0; vertex < graph.size(); vertex++) {

            if (!visited[vertex]) {

                List<Integer> component =
                        bfsComponent(graph, vertex, visited);

                componentCount++;

                System.out.println(
                    "Component " + componentCount
                    + " = " + component
                );

                if (component.size() > largestComponent.size()) {
                    largestComponent = component;
                }
            }
        }

        System.out.println();
        System.out.println(
            "Component count = " + componentCount
        );

        System.out.println(
            "Largest component = " + largestComponent
        );

        System.out.println(
            "Largest component size = "
            + largestComponent.size()
        );
    }

    public static void main(String[] args) {

        int vertexCount = 9;

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertexCount; i++) {
            graph.add(new ArrayList<>());
        }

        // Component 1
        addEdge(graph, 0, 1);
        addEdge(graph, 1, 2);

        // Component 2
        addEdge(graph, 3, 4);

        // Component 3
        addEdge(graph, 5, 6);
        addEdge(graph, 6, 7);
        addEdge(graph, 7, 8);

        printComponents(graph);
    }
}