import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class EnrollmentConflictSet {

    // 所有不重複的選課紀錄
    private Set<String> enrollmentKeys;

    // 重複的選課紀錄
    private Set<String> duplicateKeys;

    // 學號 -> 課程集合
    private Map<String, Set<String>> studentCourses;

    // 課號 -> 學生集合
    private Map<String, Set<String>> courseStudents;

    public EnrollmentConflictSet() {

        enrollmentKeys = new HashSet<>();
        duplicateKeys = new HashSet<>();

        studentCourses = new HashMap<>();
        courseStudents = new HashMap<>();
    }

    // 建立複合 key
    private String createKey(
            String studentId,
            String courseId) {

        return studentId + "|" + courseId;
    }

    // 新增選課紀錄
    public boolean addEnrollment(
            String studentId,
            String courseId) {

        String key = createKey(
            studentId,
            courseId
        );

        // 已經存在 -> 重複選課
        if (enrollmentKeys.contains(key)) {

            duplicateKeys.add(key);

            return false;
        }

        // 保存選課紀錄
        enrollmentKeys.add(key);

        // 更新學生的課程集合
        studentCourses.putIfAbsent(
            studentId,
            new HashSet<>()
        );

        studentCourses
            .get(studentId)
            .add(courseId);

        // 更新課程的學生集合
        courseStudents.putIfAbsent(
            courseId,
            new HashSet<>()
        );

        courseStudents
            .get(courseId)
            .add(studentId);

        return true;
    }

    // 查詢某學生修的所有課程
    public Set<String> getCourses(
            String studentId) {

        if (!studentCourses.containsKey(studentId)) {
            return new HashSet<>();
        }

        return new HashSet<>(
            studentCourses.get(studentId)
        );
    }

    // 查詢某門課修課人數
    public int getStudentCount(
            String courseId) {

        if (!courseStudents.containsKey(courseId)) {
            return 0;
        }

        return courseStudents
            .get(courseId)
            .size();
    }

    // 查詢重複紀錄
    public Set<String> getDuplicates() {
        return new HashSet<>(duplicateKeys);
    }

    // 輸出學生課程報告
    public void printStudentReport() {

        System.out.println(
            "===== Student Course Report ====="
        );

        for (Map.Entry<String, Set<String>> entry
                : studentCourses.entrySet()) {

            System.out.println(
                entry.getKey()
                + " -> "
                + entry.getValue()
            );
        }
    }

    // 輸出課程人數報告
    public void printCourseReport() {

        System.out.println(
            "===== Course Enrollment Report ====="
        );

        for (Map.Entry<String, Set<String>> entry
                : courseStudents.entrySet()) {

            System.out.println(
                entry.getKey()
                + " -> "
                + entry.getValue().size()
                + " students"
            );
        }
    }

    // 輸出重複紀錄
    public void printDuplicateReport() {

        System.out.println(
            "===== Duplicate Enrollment Report ====="
        );

        if (duplicateKeys.isEmpty()) {

            System.out.println(
                "No duplicate enrollment."
            );

            return;
        }

        for (String key : duplicateKeys) {
            System.out.println(key);
        }
    }

    public static void main(String[] args) {

        EnrollmentConflictSet manager =
            new EnrollmentConflictSet();

        // 正常選課
        manager.addEnrollment(
            "S001",
            "CS101"
        );

        manager.addEnrollment(
            "S001",
            "CS102"
        );

        manager.addEnrollment(
            "S002",
            "CS101"
        );

        manager.addEnrollment(
            "S002",
            "CS103"
        );

        manager.addEnrollment(
            "S003",
            "CS101"
        );

        manager.addEnrollment(
            "S003",
            "CS102"
        );

        // 重複選課
        System.out.println(
            "Duplicate test: "
            + manager.addEnrollment(
                "S001",
                "CS101"
            )
        );

        System.out.println();

        manager.printStudentReport();

        System.out.println();

        manager.printCourseReport();

        System.out.println();

        manager.printDuplicateReport();

        System.out.println();

        // 單獨查詢
        System.out.println(
            "S001 courses = "
            + manager.getCourses("S001")
        );

        System.out.println(
            "CS101 student count = "
            + manager.getStudentCount("CS101")
        );

        System.out.println(
            "CS999 student count = "
            + manager.getStudentCount("CS999")
        );
    }
}