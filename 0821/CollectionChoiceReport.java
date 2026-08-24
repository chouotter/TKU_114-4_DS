import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.ArrayDeque;

import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Queue;
import java.util.Deque;

public class CollectionChoiceReport {

    // 1. 搜尋紀錄：List + ArrayList
    public static void searchHistoryDemo() {

        System.out.println("===== 1. 保留搜尋紀錄且允許重複 =====");
        System.out.println("Interface: List");
        System.out.println("Implementation: ArrayList");

        List<String> searchHistory = new ArrayList<>();

        searchHistory.add("Java");
        searchHistory.add("Python");
        searchHistory.add("Java");
        searchHistory.add("Data Structure");

        System.out.println("操作結果：" + searchHistory);
        System.out.println("原因：List 可以保留加入順序，也允許重複資料。");
        System.out.println();
    }

    // 2. 不重複會員編號：Set + HashSet
    public static void memberIdDemo() {

        System.out.println("===== 2. 保存不重複會員編號 =====");
        System.out.println("Interface: Set");
        System.out.println("Implementation: HashSet");

        Set<String> memberIds = new HashSet<>();

        System.out.println("加入 M001：" + memberIds.add("M001"));
        System.out.println("加入 M002：" + memberIds.add("M002"));
        System.out.println("加入 M003：" + memberIds.add("M003"));

        // 重複測試
        System.out.println("再次加入 M002：" + memberIds.add("M002"));

        System.out.println("操作結果：" + memberIds);
        System.out.println("原因：Set 不允許重複元素。");
        System.out.println();
    }

    // 3. 學號查詢成績：Map + HashMap
    public static void gradeDemo() {

        System.out.println("===== 3. 以學號查詢成績 =====");
        System.out.println("Interface: Map");
        System.out.println("Implementation: HashMap");

        Map<String, Integer> grades = new HashMap<>();

        grades.put("S001", 85);
        grades.put("S002", 92);
        grades.put("S003", 78);

        String studentId = "S002";

        if (grades.containsKey(studentId)) {
            System.out.println(
                "查詢 " + studentId + " 的成績：" 
                + grades.get(studentId)
            );
        } else {
            System.out.println("找不到學號：" + studentId);
        }

        System.out.println("操作結果：" + grades);
        System.out.println("原因：Map 使用 key-value，可用學號作為 key 查詢成績。");
        System.out.println();
    }

    // 4. 列印工作：Queue + ArrayDeque
    public static void printQueueDemo() {

        System.out.println("===== 4. 依到達順序處理列印工作 =====");
        System.out.println("Interface: Queue");
        System.out.println("Implementation: ArrayDeque");

        Queue<String> printQueue = new ArrayDeque<>();

        printQueue.offer("Report.pdf");
        printQueue.offer("Homework.docx");
        printQueue.offer("Photo.jpg");

        System.out.println("等待列印：" + printQueue);

        while (!printQueue.isEmpty()) {
            String job = printQueue.poll();
            System.out.println("正在列印：" + job);
        }

        System.out.println("操作結果：" + printQueue);
        System.out.println("原因：Queue 使用 FIFO，先到的工作先處理。");
        System.out.println();
    }

    // 5. Undo：Deque + ArrayDeque
    public static void undoDemo() {

        System.out.println("===== 5. 復原最近操作 =====");
        System.out.println("Interface: Deque");
        System.out.println("Implementation: ArrayDeque");

        Deque<String> undoStack = new ArrayDeque<>();

        undoStack.push("輸入 Hello");
        undoStack.push("輸入 World");
        undoStack.push("刪除文字");

        System.out.println("操作歷程：" + undoStack);

        if (!undoStack.isEmpty()) {
            String lastAction = undoStack.pop();
            System.out.println("復原：" + lastAction);
        }

        System.out.println("剩餘歷程：" + undoStack);
        System.out.println("原因：Stack 使用 LIFO，最近的操作最先復原。");
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       Collection Choice Report");
        System.out.println("================================");
        System.out.println();

        searchHistoryDemo();

        memberIdDemo();

        gradeDemo();

        printQueueDemo();

        undoDemo();

        System.out.println("===== 報告結束 =====");
    }
}