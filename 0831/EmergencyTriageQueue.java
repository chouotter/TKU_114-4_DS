import java.util.PriorityQueue;

public class EmergencyTriageQueue {

    // 病患資料
    static class Patient {
        String medicalId;
        String name;
        int severity;
        long arrivalOrder;

        public Patient(String medicalId, String name,
                       int severity, long arrivalOrder) {
            this.medicalId = medicalId;
            this.name = name;
            this.severity = severity;
            this.arrivalOrder = arrivalOrder;
        }

        @Override
        public String toString() {
            return "Patient{" +
                    "medicalId='" + medicalId + '\'' +
                    ", name='" + name + '\'' +
                    ", severity=" + severity +
                    ", arrivalOrder=" + arrivalOrder +
                    '}';
        }
    }

    private PriorityQueue<Patient> queue;
    private long sequence;

    public EmergencyTriageQueue() {
        sequence = 0;

        queue = new PriorityQueue<>((a, b) -> {
            // 1. 危急程度越高越優先
            if (a.severity != b.severity) {
                return Integer.compare(b.severity, a.severity);
            }

            // 2. 同危急程度，越早到越優先
            if (a.arrivalOrder != b.arrivalOrder) {
                return Long.compare(a.arrivalOrder, b.arrivalOrder);
            }

            // 3. 最後比較病歷號
            return a.medicalId.compareTo(b.medicalId);
        });
    }

    // 報到
    public void checkIn(String medicalId, String name, int severity) {
        Patient patient =
                new Patient(medicalId, name, severity, sequence++);

        queue.offer(patient);

        System.out.println("報到：" + patient);
    }

    // 查看下一位，不移除
    public Patient peekNext() {
        return queue.peek();
    }

    // 叫號，並從 Queue 移除
    public Patient callNext() {
        if (queue.isEmpty()) {
            System.out.println("叫號失敗：目前候診佇列為空。");
            return null;
        }

        Patient patient = queue.poll();
        System.out.println("叫號：" + patient);

        return patient;
    }

    // 查詢目前人數
    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public static void main(String[] args) {

        EmergencyTriageQueue triage =
                new EmergencyTriageQueue();

        System.out.println("=== 急診病患報到 ===");

        triage.checkIn("M001", "王小明", 2);
        triage.checkIn("M002", "李小華", 5);
        triage.checkIn("M003", "陳大文", 3);
        triage.checkIn("M004", "林美玲", 5);
        triage.checkIn("M005", "張志強", 2);
        triage.checkIn("M006", "黃小美", 4);

        System.out.println();
        System.out.println("目前候診人數：" + triage.size());
        System.out.println("下一位病患：" + triage.peekNext());

        System.out.println();
        System.out.println("=== 開始叫號 ===");

        while (!triage.isEmpty()) {
            triage.callNext();

            System.out.println(
                    "剩餘候診人數：" + triage.size()
            );
        }

        System.out.println();
        System.out.println("=== 測試空佇列 ===");

        System.out.println(
                "查看下一位：" + triage.peekNext()
        );

        triage.callNext();
    }
}