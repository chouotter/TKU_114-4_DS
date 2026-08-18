class Equipment {

    private String id;
    private String name;
    private int availableCount;

    // Constructor
    public Equipment(String id, String name, int availableCount) {

        if (id == null || id.trim().isEmpty()) {
            this.id = "Unknown";
        } else {
            this.id = id;
        }

        if (name == null || name.trim().isEmpty()) {
            this.name = "Unknown";
        } else {
            this.name = name;
        }

        if (availableCount < 0) {
            this.availableCount = 0;
        } else {
            this.availableCount = availableCount;
        }
    }

    // 借用一個設備
    public boolean borrowOne() {
        if (availableCount > 0) {
            availableCount--;
            return true;
        }

        return false;
    }

    // 歸還設備
    public void returnItems(int quantity) {
        if (quantity > 0) {
            availableCount += quantity;
        }
    }

    // 顯示設備資料
    @Override
    public String toString() {
        return "設備編號：" + id
                + "，名稱：" + name
                + "，可借數量：" + availableCount;
    }
}


public class EquipmentInventory {

    public static void main(String[] args) {

        // 建立兩個設備
        Equipment e1 = new Equipment("E001", "Laptop", 2);
        Equipment e2 = new Equipment("E002", "Projector", 0);

        System.out.println("=== 初始設備 ===");
        System.out.println(e1);
        System.out.println(e2);

        // 測試借用成功
        System.out.println("\n=== 測試借用成功 ===");

        if (e1.borrowOne()) {
            System.out.println("Laptop 借用成功");
        } else {
            System.out.println("Laptop 借用失敗");
        }

        System.out.println(e1);

        // 測試借用失敗
        System.out.println("\n=== 測試借用失敗 ===");

        if (e2.borrowOne()) {
            System.out.println("Projector 借用成功");
        } else {
            System.out.println("Projector 借用失敗，沒有庫存");
        }

        System.out.println(e2);

        // 測試歸還
        System.out.println("\n=== 測試歸還 ===");

        e2.returnItems(3);

        System.out.println("歸還 3 個 Projector");
        System.out.println(e2);
    }
}
