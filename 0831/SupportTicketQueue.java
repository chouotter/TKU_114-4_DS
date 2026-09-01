import java.util.Comparator;
import java.util.PriorityQueue;

public class SupportTicketQueue {

    // Ticket 類別
    static class Ticket {
        private String id;
        private int severity;
        private int createdOrder;

        public Ticket(String id, int severity, int createdOrder) {
            this.id = id;
            this.severity = severity;
            this.createdOrder = createdOrder;
        }

        public String getId() {
            return id;
        }

        public int getSeverity() {
            return severity;
        }

        public int getCreatedOrder() {
            return createdOrder;
        }

        @Override
        public String toString() {
            return id + "|" + severity + "|" + createdOrder;
        }
    }

    public static void main(String[] args) {

        // 自訂 PriorityQueue 排序規則
        Comparator<Ticket> ticketComparator = (a, b) -> {

            // severity 越大，優先權越高
            if (a.getSeverity() != b.getSeverity()) {
                return Integer.compare(
                    b.getSeverity(),
                    a.getSeverity()
                );
            }

            // severity 相同時
            // createdOrder 越小，越早處理
            return Integer.compare(
                a.getCreatedOrder(),
                b.getCreatedOrder()
            );
        };

        PriorityQueue<Ticket> queue =
            new PriorityQueue<>(ticketComparator);

        // 加入測試資料
        queue.offer(new Ticket("T001", 3, 1));
        queue.offer(new Ticket("T002", 5, 2));
        queue.offer(new Ticket("T003", 3, 3));
        queue.offer(new Ticket("T004", 5, 4));
        queue.offer(new Ticket("T005", 1, 5));
        queue.offer(new Ticket("T006", 5, 6));

        System.out.println("=== Ticket Processing Order ===");

        // 依照優先權取出全部 Ticket
        while (!queue.isEmpty()) {
            Ticket ticket = queue.poll();
            System.out.println(ticket);
        }
    }
}