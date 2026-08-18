class Instructor {

    private String id;
    private String name;

    public Instructor(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "授課者編號：" + id + "，姓名：" + name;
    }
}


class Course {

    private String courseCode;
    private String title;

    // Composition：Course 裡保存 Instructor 物件
    private Instructor instructor;

    public Course(String courseCode, String title, Instructor instructor) {
        this.courseCode = courseCode;
        this.title = title;
        this.instructor = instructor;
    }

    public String summary() {
        return "課程代碼：" + courseCode
                + "，課程名稱：" + title
                + "，授課者：" + instructor.getName()
                + "（" + instructor.getId() + "）";
    }
}


public class CourseComposition {

    public static void main(String[] args) {

        // 建立 Instructor
        Instructor instructor1 = new Instructor("T001", "王老師");

        // 建立兩門課，共用同一個 Instructor
        Course course1 = new Course(
                "CS101",
                "Java 程式設計",
                instructor1
        );

        Course course2 = new Course(
                "CS102",
                "資料結構",
                instructor1
        );

        // 顯示課程資訊
        System.out.println("=== 課程資訊 ===");
        System.out.println(course1.summary());
        System.out.println(course2.summary());
    }
}