import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// 病患類別
class Patient {

    private String medicalId;
    private String name;

    public Patient(String medicalId, String name) {
        this.medicalId = medicalId;
        this.name = name;
    }

    public String getMedicalId() {
        return medicalId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return medicalId + " - " + name;
    }
}

public class ClinicQueueSystem {

    // 等候 Queue
    private Deque<Patient> waitingQueue = new ArrayDeque<>();

    // 當日已完成清單
    private List<Patient> completedList = new ArrayList<>();

    // 一般掛號
    public void register(Patient patient) {

        if (patient == null) {
            System.out.println("病患資料不可為空");
            return;
        }

        // 檢查病歷號是否重複
        for (Patient p : waitingQueue) {
            if (p.getMedicalId().equals(patient.getMedicalId())) {
                System.out.println("病歷號已在等候隊列：" 
                        + patient.getMedicalId());
                return;
            }
        }

        waitingQueue.addLast(patient);

        System.out.println("掛號成功：" + patient);
    }

    // 取消指定病歷號
    public boolean cancel(String medicalId) {

        if (medicalId == null) {
            return false;
        }

        Patient target = null;

        for (Patient patient : waitingQueue) {
            if (patient.getMedicalId().equals(medicalId)) {
                target = patient;
                break;
            }
        }

        if (target == null) {
            System.out.println("找不到病歷號：" + medicalId);
            return false;
        }

        waitingQueue.remove(target);

        System.out.println("取消掛號：" + target);
        return true;
    }

    // 叫號
    public Patient callNext() {

        if (waitingQueue.isEmpty()) {
            System.out.println("目前沒有等候病患");
            return null;
        }

        // 從 Queue 前端取出，維持 FIFO
        Patient patient = waitingQueue.pollFirst();

        // 加入完成清單
        completedList.add(patient);

        System.out.println("叫號：" + patient);

        return patient;
    }

    // 查看下一位
    public Patient peekNext() {

        if (waitingQueue.isEmpty()) {
            System.out.println("目前沒有下一位病患");
            return null;
        }

        return waitingQueue.peekFirst();
    }

    // 顯示目前等候清單
    public void showWaitingList() {

        System.out.println("===== 等候清單 =====");

        if (waitingQueue.isEmpty()) {
            System.out.println("目前無等候病患");
            return;
        }

        for (Patient patient : waitingQueue) {
            System.out.println(patient);
        }
    }

    // 顯示當日完成清單
    public void showCompletedList() {

        System.out.println("===== 當日完成清單 =====");

        if (completedList.isEmpty()) {
            System.out.println("今日尚無完成看診病患");
            return;
        }

        for (Patient patient : completedList) {
            System.out.println(patient);
        }
    }

    // 顯示等候人數
    public int waitingCount() {
        return waitingQueue.size();
    }

    public static void main(String[] args) {

        ClinicQueueSystem clinic = new ClinicQueueSystem();

        System.out.println("===== 一般掛號 =====");

        clinic.register(new Patient("P001", "Amy"));
        clinic.register(new Patient("P002", "Bob"));
        clinic.register(new Patient("P003", "Cindy"));
        clinic.register(new Patient("P004", "David"));

        System.out.println();
        clinic.showWaitingList();

        // 查看下一位
        System.out.println();
        System.out.println("===== 查看下一位 =====");
        System.out.println("下一位：" + clinic.peekNext());

        // 叫號
        System.out.println();
        System.out.println("===== 第一次叫號 =====");
        clinic.callNext();

        // P002 應該變成下一位
        System.out.println("下一位：" + clinic.peekNext());

        // 取消指定病患
        System.out.println();
        System.out.println("===== 取消掛號 =====");
        clinic.cancel("P003");

        clinic.showWaitingList();

        // 測試找不到
        System.out.println();
        clinic.cancel("P999");

        // 繼續叫號
        System.out.println();
        System.out.println("===== 繼續叫號 =====");

        clinic.callNext();
        clinic.callNext();

        // 空 Queue 測試
        clinic.callNext();

        // 顯示結果
        System.out.println();
        clinic.showWaitingList();

        System.out.println();
        clinic.showCompletedList();

        System.out.println();
        System.out.println("目前等候人數：" 
                + clinic.waitingCount());
    }
}