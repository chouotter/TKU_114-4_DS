import java.util.*;

public class MetroTransferPath {

    public static void addConnection(
            Map<String, List<String>> graph,
            String stationA,
            String stationB) {

        graph.putIfAbsent(stationA, new ArrayList<>());
        graph.putIfAbsent(stationB, new ArrayList<>());

        graph.get(stationA).add(stationB);
        graph.get(stationB).add(stationA);
    }

    public static List<String> shortestPath(
            Map<String, List<String>> graph,
            String start,
            String end) {

        if (!graph.containsKey(start) || !graph.containsKey(end)) {
            return Collections.emptyList();
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> previous = new HashMap<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(end)) {
                break;
            }

            for (String next : graph.get(current)) {

                if (!visited.contains(next)) {

                    visited.add(next);
                    previous.put(next, current);
                    queue.offer(next);
                }
            }
        }

        if (!visited.contains(end)) {
            return Collections.emptyList();
        }

        List<String> path = new ArrayList<>();

        String current = end;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        return path;
    }

    public static void printPath(
            Map<String, List<String>> graph,
            String start,
            String end) {

        List<String> path = shortestPath(graph, start, end);

        System.out.println(
            "From " + start + " to " + end
        );

        if (path.isEmpty()) {
            System.out.println("No path");
            System.out.println();
            return;
        }

        System.out.println(
            "Path = " + String.join(" -> ", path)
        );

        System.out.println(
            "Edge count = " + (path.size() - 1)
        );

        System.out.println();
    }

    public static void main(String[] args) {

        Map<String, List<String>> graph = new HashMap<>();

        addConnection(graph, "Taipei", "Zhongshan");
        addConnection(graph, "Zhongshan", "Shuanglian");
        addConnection(graph, "Shuanglian", "Minquan");
        addConnection(graph, "Taipei", "Ximen");
        addConnection(graph, "Ximen", "Beimen");
        addConnection(graph, "Beimen", "Zhongshan");
        addConnection(graph, "Minquan", "Yuanshan");

        System.out.println("Metro Transfer Path");
        System.out.println();

        printPath(graph, "Taipei", "Yuanshan");
        printPath(graph, "Taipei", "Beimen");
        printPath(graph, "Ximen", "Minquan");
    }
}