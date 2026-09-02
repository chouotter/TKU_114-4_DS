import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CourseDependencyGraph {

    // prerequisite -> 後續可以修的課程
    private Map<String, Set<String>> graph;

    public CourseDependencyGraph() {
        graph = new HashMap<>();
    }

    // 新增課程
    public boolean addCourse(String course) {

        if (graph.containsKey(course)) {
            return false;
        }

        graph.put(course, new HashSet<>());
        return true;
    }

    // 新增相依關係
    // prerequisite -> course
    public boolean addDependency(
            String prerequisite,
            String course) {

        // 課程不存在
        if (!graph.containsKey(prerequisite)
                || !graph.containsKey(course)) {
            return false;
        }

        // 不允許自己依賴自己
        if (prerequisite.equals(course)) {
            return false;
        }

        // Set 會避免重複 edge
        return graph.get(prerequisite).add(course);
    }

    // 查詢 prerequisites
    public Set<String> getPrerequisites(String course) {

        Set<String> result = new HashSet<>();

        if (!graph.containsKey(course)) {
            return result;
        }

        for (Map.Entry<String, Set<String>> entry
                : graph.entrySet()) {

            if (entry.getValue().contains(course)) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

    // 查詢後續課程
    public Set<String> getNextCourses(String course) {

        if (!graph.containsKey(course)) {
            return new HashSet<>();
        }

        return new HashSet<>(graph.get(course));
    }

    // 計算 in-degree
    public int inDegree(String course) {

        if (!graph.containsKey(course)) {
            return -1;
        }

        int count = 0;

        for (Set<String> nextCourses : graph.values()) {

            if (nextCourses.contains(course)) {
                count++;
            }
        }

        return count;
    }

    // 計算 out-degree
    public int outDegree(String course) {

        if (!graph.containsKey(course)) {
            return -1;
        }

        return graph.get(course).size();
    }

    // 印出所有課程報告
    public void printReport() {

        System.out.println(
            "===== Course Dependency Report ====="
        );

        for (String course : graph.keySet()) {

            System.out.println("Course: " + course);

            System.out.println(
                "Prerequisites: "
                + getPrerequisites(course)
            );

            System.out.println(
                "Next courses: "
                + getNextCourses(course)
            );

            System.out.println(
                "In-degree: " + inDegree(course)
            );

            System.out.println(
                "Out-degree: " + outDegree(course)
            );

            System.out.println();
        }
    }

    public static void main(String[] args) {

        CourseDependencyGraph graph =
            new CourseDependencyGraph();

        // 新增課程
        graph.addCourse("Programming");
        graph.addCourse("DataStructure");
        graph.addCourse("Algorithm");
        graph.addCourse("Database");
        graph.addCourse("AI");

        // 建立相依關係
        graph.addDependency(
            "Programming",
            "DataStructure"
        );

        graph.addDependency(
            "DataStructure",
            "Algorithm"
        );

        graph.addDependency(
            "DataStructure",
            "AI"
        );

        graph.addDependency(
            "Algorithm",
            "AI"
        );

        graph.addDependency(
            "Programming",
            "Database"
        );

        graph.printReport();

        System.out.println("=== Single Course Test ===");

        System.out.println(
            "AI prerequisites = "
            + graph.getPrerequisites("AI")
        );

        System.out.println(
            "DataStructure next courses = "
            + graph.getNextCourses("DataStructure")
        );

        System.out.println(
            "AI in-degree = "
            + graph.inDegree("AI")
        );

        System.out.println(
            "DataStructure out-degree = "
            + graph.outDegree("DataStructure")
        );
    }
}