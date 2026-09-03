import java.util.*;

public class CoursePlanningGraph {

    private Map<String, List<String>> graph;

    public CoursePlanningGraph() {
        graph = new HashMap<>();
    }

    public void addCourse(String course) {
        graph.putIfAbsent(course, new ArrayList<>());
    }

    public void addPrerequisite(
            String prerequisite,
            String course) {

        addCourse(prerequisite);
        addCourse(course);

        graph.get(prerequisite).add(course);
    }

    public boolean isReachable(
            String from,
            String to) {

        if (!graph.containsKey(from)
                || !graph.containsKey(to)) {
            return false;
        }

        Set<String> visited = new HashSet<>();

        return dfsReachable(
            from,
            to,
            visited
        );
    }

    private boolean dfsReachable(
            String current,
            String target,
            Set<String> visited) {

        if (current.equals(target)) {
            return true;
        }

        visited.add(current);

        for (String next : graph.get(current)) {

            if (!visited.contains(next)) {

                if (dfsReachable(
                        next,
                        target,
                        visited)) {

                    return true;
                }
            }
        }

        return false;
    }

    public List<String> getAffectedCourses(
            String course) {

        List<String> affected =
                new ArrayList<>();

        if (!graph.containsKey(course)) {
            return affected;
        }

        Set<String> visited = new HashSet<>();

        dfsCollect(
            course,
            visited,
            affected
        );

        return affected;
    }

    private void dfsCollect(
            String current,
            Set<String> visited,
            List<String> affected) {

        visited.add(current);

        for (String next : graph.get(current)) {

            if (!visited.contains(next)) {

                affected.add(next);

                dfsCollect(
                    next,
                    visited,
                    affected
                );
            }
        }
    }

    public void printReachability(
            String from,
            String to) {

        System.out.println(
            from + " -> " + to
            + " : "
            + isReachable(from, to)
        );
    }

    public void printAffectedCourses(
            String course) {

        List<String> affected =
                getAffectedCourses(course);

        System.out.println(
            "Affected by "
            + course
            + " = "
            + affected
        );
    }

    public void printGraph() {

        System.out.println(
            "Course Planning Graph"
        );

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

        CoursePlanningGraph system =
                new CoursePlanningGraph();

        system.addPrerequisite(
            "Programming",
            "DataStructures"
        );

        system.addPrerequisite(
            "DataStructures",
            "Algorithms"
        );

        system.addPrerequisite(
            "Programming",
            "OOP"
        );

        system.addPrerequisite(
            "OOP",
            "SoftwareEngineering"
        );

        system.addPrerequisite(
            "Algorithms",
            "AI"
        );

        system.addPrerequisite(
            "Algorithms",
            "Database"
        );

        system.printGraph();

        System.out.println(
            "=== Reachability Test ==="
        );

        system.printReachability(
            "Programming",
            "AI"
        );

        system.printReachability(
            "DataStructures",
            "Database"
        );

        system.printReachability(
            "OOP",
            "AI"
        );

        system.printReachability(
            "AI",
            "Programming"
        );

        System.out.println();

        System.out.println(
            "=== Affected Courses ==="
        );

        system.printAffectedCourses(
            "Programming"
        );

        system.printAffectedCourses(
            "DataStructures"
        );

        system.printAffectedCourses(
            "OOP"
        );
    }
}