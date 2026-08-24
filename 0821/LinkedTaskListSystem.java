public class LinkedTaskListSystem {

    // 工作資料
    static class Task {
        private String id;
        private String description;

        public Task(String id, String description) {
            this.id = id;
            this.description = description;
        }

        public String getId() {
            return id;
        }

        @Override
        public String toString() {
            return id + " - " + description;
        }
    }

    // 單向鏈結節點
    static class TaskNode {
        Task data;
        TaskNode next;

        public TaskNode(Task data) {
            this.data = data;
            this.next = null;
        }
    }

    // 自己實作的 Linked List
    static class TaskLinkedList {

        private TaskNode head;
        private int size;

        public TaskLinkedList() {
            head = null;
            size = 0;
        }

        // 新增到最前面
        public boolean addFirst(Task task) {
            if (!isValidTask(task)) {
                return false;
            }

            if (findById(task.getId()) != null) {
                System.out.println("ID 重複，新增失敗：" + task.getId());
                return false;
            }

            TaskNode newNode = new TaskNode(task);

            newNode.next = head;
            head = newNode;

            size++;

            System.out.println("addFirst：" + task);
            return true;
        }

        // 新增到最後面
        public boolean addLast(Task task) {
            if (!isValidTask(task)) {
                return false;
            }

            if (findById(task.getId()) != null) {
                System.out.println("ID 重複，新增失敗：" + task.getId());
                return false;
            }

            TaskNode newNode = new TaskNode(task);

            // 空 List
            if (head == null) {
                head = newNode;
                size++;

                System.out.println("addLast：" + task);
                return true;
            }

            TaskNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
            size++;

            System.out.println("addLast：" + task);
            return true;
        }

        // 依 ID 搜尋
        public Task findById(String id) {
            if (id == null) {
                return null;
            }

            TaskNode current = head;

            while (current != null) {

                if (current.data.getId().equals(id)) {
                    return current.data;
                }

                current = current.next;
            }

            return null;
        }

        // 依 ID 刪除
        public boolean removeById(String id) {

            if (head == null) {
                System.out.println("List 為空，無法刪除");
                return false;
            }

            // 刪除 head
            if (head.data.getId().equals(id)) {

                System.out.println("刪除：" + head.data);

                head = head.next;
                size--;

                return true;
            }

            TaskNode current = head;

            // 找「要刪除節點的前一個節點」
            while (current.next != null) {

                if (current.next.data.getId().equals(id)) {

                    System.out.println("刪除：" + current.next.data);

                    current.next = current.next.next;
                    size--;

                    return true;
                }

                current = current.next;
            }

            System.out.println("找不到 ID：" + id);
            return false;
        }

        // 插入到指定 ID 後面
        public boolean insertAfter(String existingId, Task task) {

            if (!isValidTask(task)) {
                return false;
            }

            // 新 Task ID 不可重複
            if (findById(task.getId()) != null) {
                System.out.println(
                    "ID 重複，插入失敗：" + task.getId()
                );
                return false;
            }

            TaskNode current = head;

            while (current != null) {

                if (current.data.getId().equals(existingId)) {

                    TaskNode newNode = new TaskNode(task);

                    newNode.next = current.next;
                    current.next = newNode;

                    size++;

                    System.out.println(
                        "在 " + existingId + " 後插入：" + task
                    );

                    return true;
                }

                current = current.next;
            }

            System.out.println(
                "找不到 existing ID：" + existingId
            );

            return false;
        }

        // 取得資料數量
        public int size() {
            return size;
        }

        // 顯示全部
        public void printAll() {

            System.out.println("===== Task List =====");

            if (head == null) {
                System.out.println("List 為空");
                System.out.println("size = " + size);
                return;
            }

            TaskNode current = head;

            while (current != null) {
                System.out.println(current.data);
                current = current.next;
            }

            System.out.println("size = " + size);
        }

        // 基本 Task 驗證
        private boolean isValidTask(Task task) {

            if (task == null) {
                System.out.println("Task 不可為 null");
                return false;
            }

            if (task.getId() == null ||
                task.getId().trim().isEmpty()) {

                System.out.println("Task ID 不可為空");
                return false;
            }

            return true;
        }
    }

    public static void main(String[] args) {

        // =========================
        // 1. 空 List 測試
        // =========================
        System.out.println("===== 1. 空 List 測試 =====");

        TaskLinkedList list = new TaskLinkedList();

        list.printAll();

        System.out.println(
            "搜尋 T001：" + list.findById("T001")
        );

        list.removeById("T001");

        // =========================
        // 建立測試資料
        // =========================
        System.out.println();
        System.out.println("===== 建立資料 =====");

        list.addLast(new Task("T001", "Prepare report"));
        list.addLast(new Task("T002", "Write program"));
        list.addLast(new Task("T003", "Test system"));
        list.addLast(new Task("T004", "Submit homework"));

        list.printAll();

        // =========================
        // 2. addFirst 測試
        // =========================
        System.out.println();
        System.out.println("===== 2. addFirst =====");

        list.addFirst(
            new Task("T000", "Check requirements")
        );

        list.printAll();

        // =========================
        // 3. 重複 ID 測試
        // =========================
        System.out.println();
        System.out.println("===== 3. 重複 ID =====");

        list.addLast(
            new Task("T002", "Duplicate task")
        );

        // =========================
        // 4. findById
        // =========================
        System.out.println();
        System.out.println("===== 4. 搜尋 =====");

        Task found = list.findById("T002");

        if (found != null) {
            System.out.println("找到：" + found);
        } else {
            System.out.println("找不到 T002");
        }

        // 找不到
        found = list.findById("T999");

        if (found != null) {
            System.out.println("找到：" + found);
        } else {
            System.out.println("找不到 T999");
        }

        // =========================
        // 5. insertAfter
        // =========================
        System.out.println();
        System.out.println("===== 5. insertAfter =====");

        list.insertAfter(
            "T002",
            new Task("T005", "Review code")
        );

        list.printAll();

        // 找不到 existingId
        list.insertAfter(
            "T999",
            new Task("T006", "Invalid insert")
        );

        // =========================
        // 6. 刪除 Head
        // =========================
        System.out.println();
        System.out.println("===== 6. 刪除 Head =====");

        list.removeById("T000");
        list.printAll();

        // =========================
        // 7. 刪除 Middle
        // =========================
        System.out.println();
        System.out.println("===== 7. 刪除 Middle =====");

        list.removeById("T005");
        list.printAll();

        // =========================
        // 8. 刪除 Tail
        // =========================
        System.out.println();
        System.out.println("===== 8. 刪除 Tail =====");

        list.removeById("T004");
        list.printAll();

        // =========================
        // 9. 刪除不存在 ID
        // =========================
        System.out.println();
        System.out.println("===== 9. 找不到 ID =====");

        list.removeById("T999");

        // =========================
        // 最後結果
        // =========================
        System.out.println();
        System.out.println("===== 最後結果 =====");

        list.printAll();
    }
}