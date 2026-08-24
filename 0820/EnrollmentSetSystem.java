import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Enrollment {

    private String studentId;
    private String courseCode;

    public Enrollment(String studentId, String courseCode) {
        this.studentId = studentId;
        this.courseCode = courseCode;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    // studentId + courseCode 相同，就視為同一筆報名
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Enrollment other = (Enrollment) obj;

        return Objects.equals(studentId, other.studentId)
                && Objects.equals(courseCode, other.courseCode);
    }

    // equals 使用哪些欄位，hashCode 就必須使用相同欄位
    @Override
    public int hashCode() {
        return Objects.hash(studentId, courseCode);
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "studentId='" + studentId + '\'' +
                ", courseCode='" + courseCode + '\'' +
                '}';
    }
}

public class EnrollmentSetSystem {

    public static void main(String[] args) {

        Set<Enrollment> enrollments = new HashSet<>();

        // =========================
        // 新增測試
        // =========================

        Enrollment e1 =
                new Enrollment("S001", "JAVA");

        Enrollment e2 =
                new Enrollment("S001", "DATABASE");

        Enrollment e3 =
                new Enrollment("S002", "JAVA");

        // 與 e1 身分完全相同
        Enrollment e4 =
                new Enrollment("S001", "JAVA");

        System.out.println("=== 新增測試 ===");

        boolean result1 = enrollments.add(e1);
        System.out.println("S001 加入 JAVA：" + result1);

        // 同一人可以加入不同課程
        boolean result2 = enrollments.add(e2);
        System.out.println("S001 加入 DATABASE：" + result2);

        // 不同人也可以加入同一課程
        boolean result3 = enrollments.add(e3);
        System.out.println("S002 加入 JAVA：" + result3);

        // 同一人不可重複加入同一課程
        boolean result4 = enrollments.add(e4);
        System.out.println("S001 再次加入 JAVA：" + result4);


        // =========================
        // 顯示目前報名
        // =========================

        System.out.println("\n=== 目前報名資料 ===");

        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }


        // =========================
        // contains 測試
        // =========================

        System.out.println("\n=== contains 測試 ===");

        // 注意：這是一個全新的 Object
        Enrollment search =
                new Enrollment("S001", "JAVA");

        boolean containsResult =
                enrollments.contains(search);

        System.out.println(
                "使用新物件尋找 S001 + JAVA："
                        + containsResult
        );


        // =========================
        // remove 測試
        // =========================

        System.out.println("\n=== remove 測試 ===");

        // 又建立一個新的 Object
        Enrollment removeTarget =
                new Enrollment("S001", "JAVA");

        boolean removeResult =
                enrollments.remove(removeTarget);

        System.out.println(
                "使用新物件取消 S001 + JAVA："
                        + removeResult
        );


        // 再取消一次，應該 false
        boolean removeAgain =
                enrollments.remove(
                        new Enrollment("S001", "JAVA")
                );

        System.out.println(
                "再次取消 S001 + JAVA："
                        + removeAgain
        );


        // =========================
        // 最終結果
        // =========================

        System.out.println("\n=== 最終報名資料 ===");

        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }

        System.out.println(
                "\n目前報名數：" + enrollments.size()
        );
    }
}