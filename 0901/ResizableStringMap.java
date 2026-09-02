import java.util.LinkedList;

public class ResizableStringMap {

    // Hash Table 中的一筆 key-value 資料
    static class Entry {
        String key;
        String value;

        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return key + "=" + value;
        }
    }

    private LinkedList<Entry>[] buckets;
    private int size;

    // 建立指定 bucket 數量的 Hash Table
    @SuppressWarnings("unchecked")
    public ResizableStringMap(int capacity) {
        buckets = new LinkedList[capacity];

        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }

        size = 0;
    }

    // 計算 key 應該放在哪個 bucket
    private int getIndex(String key) {
        return (key.hashCode() & 0x7fffffff) % buckets.length;
    }

    // 新增或更新資料
    public void put(String key, String value) {
        int index = getIndex(key);

        // 如果 key 已存在，只更新 value
        for (Entry entry : buckets[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        // key 不存在，新增 Entry
        buckets[index].add(new Entry(key, value));
        size++;

        // Load Factor 超過 0.75 時擴充
        if (loadFactor() > 0.75) {
            resize();
        }
    }

    // 根據 key 查詢 value
    public String get(String key) {
        int index = getIndex(key);

        for (Entry entry : buckets[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    // 計算 Load Factor
    public double loadFactor() {
        return (double) size / buckets.length;
    }

    // 擴充 Hash Table
    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Entry>[] oldBuckets = buckets;

        int newCapacity = oldBuckets.length * 2 + 1;

        buckets = new LinkedList[newCapacity];

        for (int i = 0; i < newCapacity; i++) {
            buckets[i] = new LinkedList<>();
        }

        // 將舊資料重新 hash
        for (LinkedList<Entry> bucket : oldBuckets) {
            for (Entry entry : bucket) {
                int newIndex = getIndex(entry.key);
                buckets[newIndex].add(entry);
            }
        }

        System.out.println(
            "Resize: " + oldBuckets.length + " -> " + newCapacity
        );
    }

    // 回傳目前資料筆數
    public int size() {
        return size;
    }

    // 回傳目前 bucket 數量
    public int bucketCount() {
        return buckets.length;
    }

    // 印出 Hash Table
    public void printTable() {
        System.out.println("----- Hash Table -----");

        for (int i = 0; i < buckets.length; i++) {
            System.out.println(i + ": " + buckets[i]);
        }

        System.out.println("Size = " + size);
        System.out.println("Buckets = " + buckets.length);
        System.out.printf("Load Factor = %.2f%n", loadFactor());
    }

    public static void main(String[] args) {

        ResizableStringMap map = new ResizableStringMap(3);

        System.out.println("=== Add A ===");
        map.put("A", "Apple");
        map.printTable();

        System.out.println();

        System.out.println("=== Add B ===");
        map.put("B", "Banana");
        map.printTable();

        System.out.println();

        System.out.println("=== Add C ===");
        map.put("C", "Cat");
        map.printTable();

        System.out.println();

        System.out.println("=== Add D ===");
        map.put("D", "Dog");
        map.printTable();

        System.out.println();

        System.out.println("=== Search ===");
        System.out.println("A = " + map.get("A"));
        System.out.println("C = " + map.get("C"));
        System.out.println("X = " + map.get("X"));

        System.out.println();

        System.out.println("=== Update A ===");
        map.put("A", "Ant");
        System.out.println("A = " + map.get("A"));
        System.out.println("Size = " + map.size());
    }
}