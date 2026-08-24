import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

class CourseEnrollment {

    private String studentId;
    private String name;
    private int score;
    private String tag;

    public CourseEnrollment(String studentId, String name,
                            int score, String tag) {
        this.studentId = studentId;
        this.name = name;
        this.score = score;
        this.tag = tag;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public String getTag() {
        return tag;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return studentId + " | " +
                name + " | score=" +
                score + " | tag=" + tag;
    }
}

public class CourseCollectionManager {

    // List：保存完整報名資料
    private List<CourseEnrollment> enrollments =
            new ArrayList<>();

    // Set：保存不重複學號
    private Set<String> studentIds =
            new HashSet<>();

    // Map：學號 -> 報名資料
    private Map<String, CourseEnrollment> enrollmentMap =
            new HashMap<>();


    // 新增報名
    public boolean add(CourseEnrollment enrollment) {

        if (enrollment == null ||
                enrollment.getStudentId() == null ||
                enrollment.getStudentId().trim().isEmpty()) {
            return false;
        }

        // 重複學號不可加入
        if (!studentIds.add(enrollment.getStudentId())) {
            return false;
        }

        enrollments.add(enrollment);

        enrollmentMap.put(
                enrollment.getStudentId(),
                enrollment
        );

        return true;
    }


    // 1. 修改成績
    public boolean updateScore(String studentId, int score) {

        if (studentId == null ||
                score < 0 ||
                score > 100) {
            return false;
        }

        CourseEnrollment enrollment =
                enrollmentMap.get(studentId);

        if (enrollment == null) {
            return false;
        }

        enrollment.setScore(score);

        return true;
    }


    // 2. 依 tag 搜尋
    public List<CourseEnrollment> findByTag(String tag) {

        List<CourseEnrollment> result =
                new ArrayList<>();

        if (tag == null) {
            return result;
        }

        String target = tag.trim();

        for (CourseEnrollment enrollment : enrollments) {

            String currentTag = enrollment.getTag();

            if (currentTag != null &&
                    currentTag.trim()
                            .equalsIgnoreCase(target)) {

                result.add(enrollment);
            }
        }

        return result;
    }


    // 3. 成績分布
    public Map<String, Integer> scoreDistribution() {

        Map<String, Integer> distribution =
                new HashMap<>();

        distribution.put("A", 0);
        distribution.put("B", 0);
        distribution.put("C", 0);
        distribution.put("D", 0);
        distribution.put("F", 0);

        for (CourseEnrollment enrollment : enrollments) {

            int score = enrollment.getScore();
            String grade;

            if (score >= 90) {
                grade = "A";
            } else if (score >= 80) {
                grade = "B";
            } else if (score >= 70) {
                grade = "C";
            } else if (score >= 60) {
                grade = "D";
            } else {
                grade = "F";
            }

            distribution.put(
                    grade,
                    distribution.get(grade) + 1
            );
        }

        return distribution;
    }


    // 4. 取得前 count 名
    public List<CourseEnrollment> top(int count) {

        List<CourseEnrollment> copy =
                new ArrayList<>(enrollments);

        // 成績高 -> 低
        // 同分時依 studentId 升冪
        copy.sort(
                Comparator
                        .comparingInt(
                                CourseEnrollment::getScore
                        )
                        .reversed()
                        .thenComparing(
                                CourseEnrollment::getStudentId
                        )
        );

        if (count <= 0) {
            return new ArrayList<>();
        }

        if (count >= copy.size()) {
            return copy;
        }

        return new ArrayList<>(
                copy.subList(0, count)
        );
    }


    // 5. 移除低於 minimum 的學生
    public int removeBelow(int minimum) {

        int removedCount = 0;

        Iterator<CourseEnrollment> iterator =
                enrollments.iterator();

        while (iterator.hasNext()) {

            CourseEnrollment enrollment =
                    iterator.next();

            if (enrollment.getScore() < minimum) {

                String studentId =
                        enrollment.getStudentId();

                // List
                iterator.remove();

                // Set
                studentIds.remove(studentId);

                // Map
                enrollmentMap.remove(studentId);

                removedCount++;
            }
        }

        return removedCount;
    }


    // 顯示全部資料
    public void printAll() {

        if (enrollments.isEmpty()) {
            System.out.println("(沒有資料)");
            return;
        }

        for (CourseEnrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }


    // 主程式
    public static void main(String[] args) {

        CourseCollectionManager manager =
                new CourseCollectionManager();


        // =========================
        // 至少六筆資料
        // =========================

        System.out.println("=== 新增資料 ===");

        System.out.println(
                manager.add(
                        new CourseEnrollment(
                                "S001",
                                "Amy",
                                95,
                                "Java"
                        )
                )
        );

        System.out.println(
                manager.add(
                        new CourseEnrollment(
                                "S002",
                                "Bob",
                                85,
                                "Database"
                        )
                )
        );

        System.out.println(
                manager.add(
                        new CourseEnrollment(
                                "S003",
                                "Tom",
                                85,
                                "Java"
                        )
                )
        );

        System.out.println(
                manager.add(
                        new CourseEnrollment(
                                "S004",
                                "Mary",
                                72,
                                ""
                        )
                )
        );

        System.out.println(
                manager.add(
                        new CourseEnrollment(
                                "S005",
                                "Jack",
                                65,
                                "Python"
                        )
                )
        );

        System.out.println(
                manager.add(
                        new CourseEnrollment(
                                "S006",
                                "John",
                                50,
                                "Java"
                        )
                )
        );


        // 重複學號測試
        System.out.println(
                manager.add(
                        new CourseEnrollment(
                                "S001",
                                "Duplicate Amy",
                                100,
                                "AI"
                        )
                )
        );


        System.out.println("\n=== 原始資料 ===");
        manager.printAll();


        // =========================
        // updateScore
        // =========================

        System.out.println("\n=== 修改成績 ===");

        boolean updateResult =
                manager.updateScore("S005", 88);

        System.out.println(
                "S005 修改成績：" + updateResult
        );

        manager.printAll();


        // =========================
        // findByTag
        // =========================

        System.out.println("\n=== 搜尋 Java Tag ===");

        List<CourseEnrollment> javaStudents =
                manager.findByTag("Java");

        for (CourseEnrollment enrollment : javaStudents) {
            System.out.println(enrollment);
        }


        // 空白 tag 測試
        System.out.println("\n=== 搜尋空白 Tag ===");

        List<CourseEnrollment> blankTag =
                manager.findByTag(" ");

        for (CourseEnrollment enrollment : blankTag) {
            System.out.println(enrollment);
        }


        // =========================
        // scoreDistribution
        // =========================

        System.out.println("\n=== 成績分布 ===");

        Map<String, Integer> distribution =
                manager.scoreDistribution();

        System.out.println(
                "A：" + distribution.get("A")
        );

        System.out.println(
                "B：" + distribution.get("B")
        );

        System.out.println(
                "C：" + distribution.get("C")
        );

        System.out.println(
                "D：" + distribution.get("D")
        );

        System.out.println(
                "F：" + distribution.get("F")
        );


        // =========================
        // top
        // =========================

        System.out.println("\n=== 前 3 名 ===");

        List<CourseEnrollment> top3 =
                manager.top(3);

        for (CourseEnrollment enrollment : top3) {
            System.out.println(enrollment);
        }


        // count 大於人數
        System.out.println("\n=== Top 100 ===");

        List<CourseEnrollment> top100 =
                manager.top(100);

        for (CourseEnrollment enrollment : top100) {
            System.out.println(enrollment);
        }


        // =========================
        // removeBelow
        // =========================

        System.out.println(
                "\n=== 移除低於 70 分 ==="
        );

        int removed =
                manager.removeBelow(70);

        System.out.println(
                "移除人數：" + removed
        );

        System.out.println("\n=== 移除後資料 ===");
        manager.printAll();


        // =========================
        // 驗證 Map / Set 一致
        // =========================

        System.out.println("\n=== 驗證移除結果 ===");

        System.out.println(
                "更新已被移除的 S006："
                        + manager.updateScore("S006", 100)
        );

        System.out.println(
                "更新仍存在的 S001："
                        + manager.updateScore("S001", 98)
        );
    }
}