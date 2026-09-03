import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class Q12_CampusDispatchSystem {

    public record Request(
            String id,
            String location,
            int priority,
            long sequence) {
    }

    private final Map<String, Set<String>> graph;
    private final Map<String, Request> requestMap;
    private final PriorityQueue<Request> pending;

    public Q12_CampusDispatchSystem() {
        graph = new HashMap<>();
        requestMap = new HashMap<>();

        Comparator<Request> comparator = Comparator
                .comparingInt(Request::priority)
                .thenComparingLong(Request::sequence)
                .thenComparing(Request::id);

        pending = new PriorityQueue<>(comparator);
    }

    public boolean addLocation(String location) {
        if (location == null || location.isBlank()) {
            return false;
        }

        if (graph.containsKey(location)) {
            return false;
        }

        graph.put(location, new LinkedHashSet<>());

        return true;
    }

    public boolean addRoad(String first, String second) {
        if (first == null || second == null) {
            return false;
        }

        if (!graph.containsKey(first)
                || !graph.containsKey(second)) {
            return false;
        }

        if (first.equals(second)) {
            return false;
        }

        if (graph.get(first).contains(second)) {
            return false;
        }

        graph.get(first).add(second);
        graph.get(second).add(first);

        return true;
    }

    public boolean submit(Request request) {
        if (request == null) {
            return false;
        }

        if (request.id() == null
                || request.id().isBlank()
                || request.location() == null
                || !graph.containsKey(request.location())) {
            return false;
        }

        if (requestMap.containsKey(request.id())) {
            return false;
        }

        requestMap.put(request.id(), request);
        pending.offer(request);

        return true;
    }

    public Request nextReachable(String serviceCenter) {
        if (serviceCenter == null
                || !graph.containsKey(serviceCenter)) {
            return null;
        }

        List<Request> unreachable = new ArrayList<>();
        Request result = null;

        while (!pending.isEmpty()) {
            Request request = pending.poll();

            if (isReachable(serviceCenter, request.location())) {
                result = request;
                requestMap.remove(request.id());
                break;
            }

            unreachable.add(request);
        }

        pending.addAll(unreachable);

        return result;
    }

    private boolean isReachable(String start, String target) {
        if (!graph.containsKey(start)
                || !graph.containsKey(target)) {
            return false;
        }

        if (start.equals(target)) {
            return true;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (String neighbor : graph.get(current)) {
                if (!visited.contains(neighbor)) {
                    if (neighbor.equals(target)) {
                        return true;
                    }

                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }

        return false;
    }

    public List<String> route(String start, String target) {
        List<String> result = new ArrayList<>();

        if (start == null
                || target == null
                || !graph.containsKey(start)
                || !graph.containsKey(target)) {
            return result;
        }

        if (start.equals(target)) {
            result.add(start);
            return result;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> predecessor = new HashMap<>();

        queue.offer(start);
        visited.add(start);

        boolean found = false;

        while (!queue.isEmpty() && !found) {
            String current = queue.poll();

            for (String neighbor : graph.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    predecessor.put(neighbor, current);
                    queue.offer(neighbor);

                    if (neighbor.equals(target)) {
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            return result;
        }

        String current = target;

        while (current != null) {
            result.add(current);

            if (current.equals(start)) {
                break;
            }

            current = predecessor.get(current);
        }

        java.util.Collections.reverse(result);

        return result;
    }

    public int pendingCount() {
        return pending.size();
    }
}