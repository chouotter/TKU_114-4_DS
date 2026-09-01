public class IntegerStringHashTable {

    // Linked List 的節點
    static class Node {
        int key;
        String value;
        Node next;

        public Node(int key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets;
    private int size;

    public IntegerStringHashTable(int bucketCount) {

        if (bucketCount <= 0) {
            throw new IllegalArgumentException(
                    "bucketCount must be greater than 0."
            );
        }

        buckets = new Node[bucketCount];
        size = 0;
    }

    // Hash function
    private int hash(int key) {
        return Math.floorMod(key, buckets.length);
    }

    // 新增或更新
    public void put(int key, String value) {

        int index = hash(key);

        Node current = buckets[index];

        // 先找是否已經有相同 key
        while (current != null) {

            if (current.key == key) {

                // 相同 key -> 更新 value
                current.value = value;

                return;
            }

            current = current.next;
        }

        // 找不到 -> 建立新 Node
        Node newNode = new Node(key, value);

        // 插入 chain 最前面
        newNode.next = buckets[index];
        buckets[index] = newNode;

        size++;
    }

    // 查詢 value
    public String get(int key) {

        int index = hash(key);

        Node current = buckets[index];

        while (current != null) {

            if (current.key == key) {
                return current.value;
            }

            current = current.next;
        }

        return null;
    }

    // 是否包含指定 key
    public boolean containsKey(int key) {

        int index = hash(key);

        Node current = buckets[index];

        while (current != null) {

            if (current.key == key) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // 移除指定 key
    public String remove(int key) {

        int index = hash(key);

        Node current = buckets[index];
        Node previous = null;

        while (current != null) {

            if (current.key == key) {

                // 要刪除的是第一個 Node
                if (previous == null) {
                    buckets[index] = current.next;
                }

                // 要刪除的是中間或最後 Node
                else {
                    previous.next = current.next;
                }

                size--;

                return current.value;
            }

            previous = current;
            current = current.next;
        }

        // 找不到
        return null;
    }

    // Hash Table 目前資料數量
    public int size() {
        return size;
    }

    // 輸出所有 bucket
    public void bucketReport() {

        System.out.println("=== Bucket Report ===");

        for (int i = 0; i < buckets.length; i++) {

            System.out.print(
                    "bucket[" + i + "]"
            );

            Node current = buckets[i];

            if (current == null) {
                System.out.println(" -> empty");
                continue;
            }

            while (current != null) {

                System.out.print(
                        " -> (" +
                        current.key +
                        ", " +
                        current.value +
                        ")"
                );

                current = current.next;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        IntegerStringHashTable table =
                new IntegerStringHashTable(5);

        System.out.println("=== 新增資料 ===");

        table.put(1, "Apple");
        table.put(6, "Banana");
        table.put(11, "Cat");
        table.put(2, "Dog");
        table.put(7, "Egg");
        table.put(3, "Fish");

        table.bucketReport();

        System.out.println();
        System.out.println(
                "目前 size = " + table.size()
        );

        System.out.println();
        System.out.println("=== 查詢測試 ===");

        System.out.println(
                "get(1) = " + table.get(1)
        );

        System.out.println(
                "get(6) = " + table.get(6)
        );

        System.out.println(
                "get(100) = " + table.get(100)
        );

        System.out.println(
                "containsKey(11) = "
                        + table.containsKey(11)
        );

        System.out.println(
                "containsKey(99) = "
                        + table.containsKey(99)
        );

        System.out.println();
        System.out.println("=== 更新相同 Key ===");

        int beforeSize = table.size();

        table.put(6, "Blueberry");

        int afterSize = table.size();

        System.out.println(
                "get(6) = " + table.get(6)
        );

        System.out.println(
                "更新前 size = " + beforeSize
        );

        System.out.println(
                "更新後 size = " + afterSize
        );

        System.out.println();
        table.bucketReport();

        System.out.println();
        System.out.println("=== Remove 測試 ===");

        System.out.println(
                "remove(6) = " + table.remove(6)
        );

        System.out.println(
                "remove(100) = " + table.remove(100)
        );

        System.out.println(
                "目前 size = " + table.size()
        );

        System.out.println();

        table.bucketReport();

        System.out.println();
        System.out.println("=== 負數 Key 測試 ===");

        table.put(-1, "Negative");

        System.out.println(
                "get(-1) = " + table.get(-1)
        );

        table.bucketReport();
    }
}