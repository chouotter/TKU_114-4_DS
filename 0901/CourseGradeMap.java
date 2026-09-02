import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CourseGradeMap {

    private Map<String, List<Integer>> gradeMap;

    public CourseGradeMap() {
        gradeMap = new TreeMap<>();
    }

    // 新增成績
    public void addGrade(String courseId, int grade) {

        gradeMap.putIfAbsent(courseId, new ArrayList<>());

        gradeMap.get(courseId).add(grade);
    }

    // 計算平均
    public double getAverage(String courseId) {

        List<Integer> grades = gradeMap.get(courseId);

        if (grades == null || grades.isEmpty()) {
            return 0.0;
        }

        int total = 0;

        for (int grade : grades) {
            total += grade;
        }

        return (double) total / grades.size();
    }

    // 找最高分
    public int getHighest(String courseId) {

        List<Integer> grades = gradeMap.get(courseId);

        if (grades == null || grades.isEmpty()) {
            return -1;
        }

        int highest = grades.get(0);

        for (int grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }

        return highest;
    }

    // 輸出所有課程報告
    public void printReport() {

        System.out.println("===== Course Grade Report =====");

        for (Map.Entry<String, List<Integer>> entry : gradeMap.entrySet()) {

            String courseId = entry.getKey();
            List<Integer> grades = entry.getValue();

            System.out.println("Course: " + courseId);
            System.out.println("Grades: " + grades);
            System.out.printf(
                "Average: %.2f%n",
                getAverage(courseId)
            );
            System.out.println(
                "Highest: " + getHighest(courseId)
            );
            System.out.println();
        }
    }

    public static void main(String[] args) {

        CourseGradeMap manager = new CourseGradeMap();

        // CS103
        manager.addGrade("CS103", 60);
        manager.addGrade("CS103", 75);
        manager.addGrade("CS103", 85);

        // CS101
        manager.addGrade("CS101", 80);
        manager.addGrade("CS101", 90);
        manager.addGrade("CS101", 70);

        // CS102
        manager.addGrade("CS102", 95);
        manager.addGrade("CS102", 88);

        System.out.println("=== Single Course Test ===");

        System.out.printf(
            "CS101 Average = %.2f%n",
            manager.getAverage("CS101")
        );

        System.out.println(
            "CS101 Highest = " + manager.getHighest("CS101")
        );

        System.out.println();

        manager.printReport();
    }
}