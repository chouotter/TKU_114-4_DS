import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ServiceCenterWorkflow {

    // =========================
    // ServiceTicket
    // =========================
    static class ServiceTicket {

        private String id;
        private String customerName;
        private String status;

        public ServiceTicket(String id, String customerName) {
            this.id = id;
            this.customerName = customerName;
            this.status = "WAITING";
        }

        public String getId() {
            return id;
        }

        public String getCustomerName() {
            return customerName;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        @Override
        public String toString() {
            return id + " - " + customerName + " - " + status;
        }
    }

    // Map：依 ticket id 查詢
    private Map<String, ServiceTicket> ticketMap =
            new HashMap<>();

    // Queue：等待服務
    private Deque<ServiceTicket> waitingQueue =
            new ArrayDeque<>();

    // Stack：完成歷程
    private Deque<ServiceTicket> completedStack =
            new ArrayDeque<>();

    // Set：防止重複 ID
    private Set<String> usedIds =
            new HashSet<>();


    // =========================
    // 1. createTicket
    // =========================
    public boolean createTicket(String id, String customerName) {

        if (id == null || id.trim().isEmpty()) {
            System.out.println("Ticket ID 不可為空");
            return false;
        }

        if (customerName == null || customerName.trim().isEmpty()) {
            System.out.println("客戶名稱不可為空");
            return false;
        }

        // Set 防止重複 ID
        if (usedIds.contains(id)) {
            System.out.println("Ticket ID 重複：" + id);
            return false;
        }

        ServiceTicket ticket =
                new ServiceTicket(id, customerName);

        usedIds.add(id);
        ticketMap.put(id, ticket);

        // Queue 尾端
        waitingQueue.addLast(ticket);

        System.out.println("建立 Ticket：" + ticket);

        return true;
    }


    // =========================
    // 2. processNext
    // =========================
    public ServiceTicket processNext() {

        if (waitingQueue.isEmpty()) {
            System.out.println("等待 Queue 為空，無法處理");
            return null;
        }

        // FIFO：從前端取出
        ServiceTicket ticket =
                waitingQueue.pollFirst();

        ticket.setStatus("COMPLETED");

        // 放入完成 Stack
        completedStack.push(ticket);

        System.out.println("完成服務：" + ticket);

        return ticket;
    }


    // =========================
    // 3. cancelWaiting
    // =========================
    public boolean cancelWaiting(String id) {

        ServiceTicket ticket = ticketMap.get(id);

        // ID 不存在
        if (ticket == null) {
            System.out.println("找不到 Ticket：" + id);
            return false;
        }

        // 只能取消 WAITING
        if (!ticket.getStatus().equals("WAITING")) {
            System.out.println(
                "Ticket 已處理，無法取消：" + id
            );
            return false;
        }

        // 從等待 Queue 移除
        boolean removed = waitingQueue.remove(ticket);

        if (!removed) {
            System.out.println(
                "Ticket 不在等待 Queue：" + id
            );
            return false;
        }

        ticket.setStatus("CANCELLED");

        System.out.println("取消 Ticket：" + ticket);

        return true;
    }


    // =========================
    // 4. undoLastCompletion
    // =========================
    public ServiceTicket undoLastCompletion() {

        if (completedStack.isEmpty()) {
            System.out.println("沒有完成紀錄可以 Undo");
            return null;
        }

        // Stack：取最近完成的一筆
        ServiceTicket ticket =
                completedStack.pop();

        ticket.setStatus("WAITING");

        // 老師指定：放回 Queue 前端
        waitingQueue.addFirst(ticket);

        System.out.println(
            "Undo 完成紀錄：" + ticket
        );

        return ticket;
    }


    // =========================
    // 5. findById
    // =========================
    public ServiceTicket findById(String id) {

        ServiceTicket ticket =
                ticketMap.get(id);

        if (ticket == null) {
            System.out.println(
                "找不到 Ticket：" + id
            );
            return null;
        }

        return ticket;
    }


    // =========================
    // 6. printSummary
    // =========================
    public void printSummary() {

        int waiting = 0;
        int completed = 0;
        int cancelled = 0;

        for (ServiceTicket ticket : ticketMap.values()) {

            if (ticket.getStatus().equals("WAITING")) {
                waiting++;
            } else if (ticket.getStatus().equals("COMPLETED")) {
                completed++;
            } else if (ticket.getStatus().equals("CANCELLED")) {
                cancelled++;
            }
        }

        System.out.println("===== Summary =====");

        System.out.println(
            "全部 Ticket：" + ticketMap.size()
        );

        System.out.println(
            "等待中：" + waiting
        );

        System.out.println(
            "已完成：" + completed
        );

        System.out.println(
            "已取消：" + cancelled
        );

        System.out.println(
            "Waiting Queue：" + waitingQueue
        );

        System.out.println(
            "Completed Stack：" + completedStack
        );
    }


    // =========================
    // Main Test
    // =========================
    public static void main(String[] args) {

        ServiceCenterWorkflow system =
                new ServiceCenterWorkflow();


        // =========================
        // 測試 1：空 Queue
        // =========================
        System.out.println(
            "===== 測試 1：空 Queue ====="
        );

        system.processNext();


        // =========================
        // 建立 Ticket
        // =========================
        System.out.println();
        System.out.println(
            "===== 建立 Ticket ====="
        );

        system.createTicket("T001", "Amy");
        system.createTicket("T002", "Bob");
        system.createTicket("T003", "Cindy");
        system.createTicket("T004", "David");


        // =========================
        // 測試 2：重複 ID
        // =========================
        System.out.println();
        System.out.println(
            "===== 測試 2：重複 ID ====="
        );

        system.createTicket("T002", "Eric");


        // =========================
        // 處理兩筆
        // =========================
        System.out.println();
        System.out.println(
            "===== 處理 Ticket ====="
        );

        system.processNext(); // T001
        system.processNext(); // T002


        // =========================
        // 查詢
        // =========================
        System.out.println();
        System.out.println(
            "===== 查詢 Ticket ====="
        );

        ServiceTicket found =
                system.findById("T002");

        if (found != null) {
            System.out.println(
                "查詢結果：" + found
            );
        }


        // =========================
        // 測試 3：取消等待 Ticket
        // =========================
        System.out.println();
        System.out.println(
            "===== 測試 3：取消等待 Ticket ====="
        );

        system.cancelWaiting("T003");


        // =========================
        // 測試 4：取消已完成
        // =========================
        System.out.println();
        System.out.println(
            "===== 測試 4：取消已完成 Ticket ====="
        );

        system.cancelWaiting("T001");


        // =========================
        // 測試 5：取消不存在 ID
        // =========================
        System.out.println();
        System.out.println(
            "===== 測試 5：取消不存在 ID ====="
        );

        system.cancelWaiting("T999");


        // =========================
        // Undo 前狀態
        // =========================
        System.out.println();
        System.out.println(
            "===== Undo 前 ====="
        );

        system.printSummary();


        // =========================
        // 測試 6：連續兩次 Undo
        // =========================
        System.out.println();
        System.out.println(
            "===== 測試 6：連續兩次 Undo ====="
        );

        system.undoLastCompletion();
        system.undoLastCompletion();


        // =========================
        // Undo 後狀態
        // =========================
        System.out.println();
        System.out.println(
            "===== Undo 後 ====="
        );

        system.printSummary();


        // =========================
        // 繼續處理
        // =========================
        System.out.println();
        System.out.println(
            "===== 繼續處理 ====="
        );

        while (!system.waitingQueue.isEmpty()) {
            system.processNext();
        }


        // =========================
        // 再測空 Queue
        // =========================
        System.out.println();
        System.out.println(
            "===== 再測空 Queue ====="
        );

        system.processNext();


        // =========================
        // 最終統計
        // =========================
        System.out.println();
        System.out.println(
            "===== 最終結果 ====="
        );

        system.printSummary();
    }
}