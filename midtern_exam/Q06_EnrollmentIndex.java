import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Q06_EnrollmentIndex {

    private final Map<String, Set<String>> enrollments = new HashMap<>();

    public boolean enroll(String courseCode, String studentId) {
        if (!isValid(courseCode) || !isValid(studentId)) {
            return false;
        }

        courseCode = courseCode.trim();
        studentId = studentId.trim();

        Set<String> students = enrollments.get(courseCode);

        if (students == null) {
            students = new HashSet<>();
            enrollments.put(courseCode, students);
        }

        return students.add(studentId);
    }

    public boolean drop(String courseCode, String studentId) {
        if (!isValid(courseCode) || !isValid(studentId)) {
            return false;
        }

        courseCode = courseCode.trim();
        studentId = studentId.trim();

        Set<String> students = enrollments.get(courseCode);

        if (students == null) {
            return false;
        }

        boolean removed = students.remove(studentId);

        if (!removed) {
            return false;
        }

        if (students.isEmpty()) {
            enrollments.remove(courseCode);
        }

        return true;
    }

    public int courseSize(String courseCode) {
        if (!isValid(courseCode)) {
            return 0;
        }

        Set<String> students = enrollments.get(courseCode.trim());

        if (students == null) {
            return 0;
        }

        return students.size();
    }

    public List<String> studentsOf(String courseCode) {
        List<String> result = new ArrayList<>();

        if (!isValid(courseCode)) {
            return result;
        }

        Set<String> students = enrollments.get(courseCode.trim());

        if (students == null) {
            return result;
        }

        result.addAll(students);
        result.sort(String::compareTo);

        return result;
    }

    public List<String> coursesOf(String studentId) {
        List<String> result = new ArrayList<>();

        if (!isValid(studentId)) {
            return result;
        }

        studentId = studentId.trim();

        for (Map.Entry<String, Set<String>> entry : enrollments.entrySet()) {
            if (entry.getValue().contains(studentId)) {
                result.add(entry.getKey());
            }
        }

        result.sort(String::compareTo);

        return result;
    }

    public Map<String, Integer> summary() {
        Map<String, Integer> result = new TreeMap<>();

        for (Map.Entry<String, Set<String>> entry : enrollments.entrySet()) {
            result.put(entry.getKey(), entry.getValue().size());
        }

        return result;
    }

    private boolean isValid(String text) {
        return text != null && !text.trim().isEmpty();
    }
}