import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class DeliveryWorkflowSystem {

    // 配送工作
    static class DeliveryTask {

        private String id;
        private String destination;
        private String status;

        public DeliveryTask(String id, String destination) {
            this.id = id;
            this.destination = destination;
            this.status = "WAITING";
        }

        public String getId() {
            return id;
        }

        public String getDestination() {
            return destination;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        @Override
        public String toString() {
            return id + " - " + destination + " - " + status;
        }
    }

    // Map：依配送編號查詢
    private Map<String, DeliveryTask> taskMap = new HashMap<>();

    // Queue：等待配送
    private Deque<DeliveryTask> waitingQueue = new ArrayDeque<>();

    // Stack：已完成歷程
    private Deque<DeliveryTask> completedStack = new ArrayDeque<>();

    // 新增配送工作
    public boolean addTask(String id, String destination) {

        if (id == null || id.trim().isEmpty()) {
            System.out.println("配送編號不可為空");
            return false;
        }

        if (destination == null || destination.trim().isEmpty()) {
            System.out.println("配送地點不可為空");
            return false;
        }

        // 重複 ID 不得加入
        if (taskMap.containsKey(id)) {
            System.out.println("配送編號重複，新增失敗：" + id);
            return false;
        }

        DeliveryTask task = new DeliveryTask(id, destination);

        // 加入 Map
        taskMap.put(id, task);

        // 加入 Queue 尾端
        waitingQueue.addLast(task);

        System.out.println("新增配送：" + task);
        return true;
    }

    // 處理下一筆配送
    public DeliveryTask processNext() {

        if (waitingQueue.isEmpty()) {
            System.out.println("目前沒有等待配送工作");
            return null;
        }

        // Queue FIFO
        DeliveryTask task = waitingQueue.pollFirst();

        task.setStatus("COMPLETED");

        // 放入完成 Stack
        completedStack.push(task);

        System.out.println("完成配送：" + task);

        return task;
    }

    // Undo 最近完成的一筆
    public DeliveryTask undo() {

        if (completedStack.isEmpty()) {
            System.out.println("沒有可以 Undo 的配送工作");
            return null;
        }

        // Stack LIFO
        DeliveryTask task = completedStack.pop();

        task.setStatus("WAITING");

        // 復原後重新加入等待 Queue
        waitingQueue.addLast(task);

        System.out.println("Undo 配送：" + task);

        return task;
    }

    // 依配送編號查詢
    public DeliveryTask findTask(String id) {

        DeliveryTask task = taskMap.get(id);

        if (task == null) {
            System.out.println("找不到配送編號：" + id);
            return null;
        }

        return task;
    }

    // 顯示等待配送
    public void showWaitingTasks() {

        System.out.println("===== 等待配送 =====");

        if (waitingQueue.isEmpty()) {
            System.out.println("目前沒有等待配送工作");
            return;
        }

        for (DeliveryTask task : waitingQueue) {
            System.out.println(task);
        }
    }

    // 顯示完成歷程
    public void showCompletedTasks() {

        System.out.println("===== 完成歷程 =====");

        if (completedStack.isEmpty()) {
            System.out.println("目前沒有完成配送工作");
            return;
        }

        for (DeliveryTask task : completedStack) {
            System.out.println(task);
        }
    }

    // 統計
    public void showStatistics() {

        System.out.println("===== 配送統計 =====");
        System.out.println("全部工作數：" + taskMap.size());
        System.out.println("等待配送數：" + waitingQueue.size());
        System.out.println("已完成數：" + completedStack.size());
    }

    public static void main(String[] args) {

        DeliveryWorkflowSystem system =
                new DeliveryWorkflowSystem();

        // =====================
        // 新增配送
        // =====================
        System.out.println("===== 新增配送 =====");

        system.addTask("D001", "Taipei");
        system.addTask("D002", "New Taipei");
        system.addTask("D003", "Taoyuan");
        system.addTask("D004", "Hsinchu");

        // 重複 ID 測試
        system.addTask("D002", "Taichung");

        System.out.println();
        system.showWaitingTasks();

        // =====================
        // 處理配送
        // =====================
        System.out.println();
        System.out.println("===== 處理配送 =====");

        system.processNext();
        system.processNext();

        // 此時 D001、D002 已完成
        System.out.println();
        system.showWaitingTasks();

        System.out.println();
        system.showCompletedTasks();

        // =====================
        // 查詢
        // =====================
        System.out.println();
        System.out.println("===== 查詢 =====");

        DeliveryTask task = system.findTask("D002");

        if (task != null) {
            System.out.println("查詢結果：" + task);
        }

        // 找不到測試
        system.findTask("D999");

        // =====================
        // Undo
        // =====================
        System.out.println();
        System.out.println("===== Undo =====");

        system.undo();

        System.out.println();
        system.showWaitingTasks();

        System.out.println();
        system.showCompletedTasks();

        // =====================
        // 統計
        // =====================
        System.out.println();
        system.showStatistics();

        // 繼續處理
        System.out.println();
        System.out.println("===== 繼續處理 =====");

        while (!system.waitingQueue.isEmpty()) {
            system.processNext();
        }

        // 空 Queue 測試
        system.processNext();

        System.out.println();
        system.showStatistics();
    }
}