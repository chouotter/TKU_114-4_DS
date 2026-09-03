import java.util.*;

public class CampusNavigationSystem {

    private Map<String, List<String>> graph;

    public CampusNavigationSystem() {
        graph = new HashMap<>();
    }

    public void addLocation(String location) {
        graph.putIfAbsent(location, new ArrayList<>());
    }

    public void addRoad(String locationA, String locationB) {

        addLocation(locationA);
        addLocation(locationB);

        graph.get(locationA).add(locationB);
        graph.get(locationB).add(locationA);
    }

    public List<String> findShortestPath(
            String start,
            String end) {

        if (!graph.containsKey(start)
                || !graph.containsKey(end)) {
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

    public void printPath(String start, String end) {

        System.out.println(
            "From " + start + " to " + end
        );

        List<String> path =
                findShortestPath(start, end);

        if (path.isEmpty()) {

            System.out.println("No path found.");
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

    public void printGraph() {

        System.out.println("Campus Map");

        for (Map.Entry<String, List<String>> entry
                : graph.entrySet()) {

            System.out.println(
                entry.getKey()
                + " -> "
                + entry.getValue()
            );
        }

        System.out.println();
    }

    public static void main(String[] args) {

        CampusNavigationSystem campus =
                new CampusNavigationSystem();

        campus.addRoad("Library", "Cafeteria");
        campus.addRoad("Library", "Classroom");
        campus.addRoad("Cafeteria", "Gym");
        campus.addRoad("Classroom", "Lab");
        campus.addRoad("Lab", "Dormitory");
        campus.addRoad("Gym", "Dormitory");

        campus.printGraph();

        campus.printPath(
            "Library",
            "Dormitory"
        );

        campus.printPath(
            "Library",
            "Gym"
        );

        campus.printPath(
            "Cafeteria",
            "Lab"
        );

        campus.printPath(
            "Library",
            "Unknown"
        );
    }
}