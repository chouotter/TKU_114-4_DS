class CourseGrade {

    private String studentId;
    private String name;
    private int regularScore;
    private int midtermScore;
    private int finalExamScore;
    private int attendance;

    public CourseGrade(String studentId, String name,
                       int regularScore, int midtermScore,
                       int finalExamScore, int attendance) {

        this.studentId = studentId;
        this.name = name;
        this.regularScore = validateScore(regularScore);
        this.midtermScore = validateScore(midtermScore);
        this.finalExamScore = validateScore(finalExamScore);
        this.attendance = validateScore(attendance);
    }

    // 成績限制 0 ~ 100
    private int validateScore(int score) {
        if (score < 0) {
            return 0;
        }

        if (score > 100) {
            return 100;
        }

        return score;
    }

    // 計算總成績
    public double calculateFinalScore() {
        return regularScore * 0.5
                + midtermScore * 0.2
                + finalExamScore * 0.2
                + attendance * 0.1;
    }

    // 判斷等第
    public String getLevel() {

        double score = calculateFinalScore();

        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "學號：" + studentId
                + "，姓名：" + name
                + "，平時：" + regularScore
                + "，期中：" + midtermScore
                + "，期末：" + finalExamScore
                + "，出席：" + attendance
                + "，總分：" + String.format("%.1f", calculateFinalScore())
                + "，等第：" + getLevel();
    }
}


public class CourseGradeManager {

    public static void main(String[] args) {

        // 建立至少五筆資料
        CourseGrade[] grades = {
                new CourseGrade("S001", "王小明", 90, 85, 88, 100),
                new CourseGrade("S002", "李小華", 75, 70, 80, 90),
                new CourseGrade("S003", "陳大偉", 95, 92, 96, 100),
                new CourseGrade("S004", "林美玲", 55, 50, 45, 80),
                new CourseGrade("S005", "張志豪", 65, 60, 58, 70)
        };

        // 輸出所有資料
        System.out.println("=== 所有學生成績 ===");

        for (CourseGrade grade : grades) {
            System.out.println(grade);
        }


        // 計算全班平均
        double total = 0;

        for (CourseGrade grade : grades) {
            total += grade.calculateFinalScore();
        }

        double average = total / grades.length;

        System.out.println("\n=== 全班平均 ===");
        System.out.printf("平均成績：%.1f%n", average);


        // 找出最高分
        CourseGrade highest = grades[0];

        for (CourseGrade grade : grades) {

            if (grade.calculateFinalScore()
                    > highest.calculateFinalScore()) {

                highest = grade;
            }
        }

        System.out.println("\n=== 最高分 ===");
        System.out.println(highest);


        // 輸出不及格名單
        System.out.println("\n=== 不及格名單 ===");

        boolean hasFailed = false;

        for (CourseGrade grade : grades) {

            if (grade.calculateFinalScore() < 60) {
                System.out.println(
                        grade.getStudentId()
                                + " "
                                + grade.getName()
                                + "，總分："
                                + String.format("%.1f",
                                grade.calculateFinalScore())
                );

                hasFailed = true;
            }
        }

        if (!hasFailed) {
            System.out.println("沒有不及格學生");
        }
    }
}