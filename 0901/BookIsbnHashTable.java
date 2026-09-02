import java.util.LinkedList;

public class BookIsbnHashTable {

    // 一筆圖書資料
    static class Entry {
        String isbn;
        String title;

        Entry(String isbn, String title) {
            this.isbn = isbn;
            this.title = title;
        }

        @Override
        public String toString() {
            return isbn + "=" + title;
        }
    }

    private LinkedList<Entry>[] buckets;
    private int size;

    // 建立 Hash Table
    @SuppressWarnings("unchecked")
    public BookIsbnHashTable(int capacity) {

        buckets = new LinkedList[capacity];

        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }

        size = 0;
    }

    // 計算 ISBN 所屬的 bucket
    private int getIndex(String isbn) {
        return (isbn.hashCode() & 0x7fffffff)
                % buckets.length;
    }

    // 新增或更新圖書
    public void put(String isbn, String title) {

        int index = getIndex(isbn);

        // ISBN 已存在 -> 更新書名
        for (Entry entry : buckets[index]) {

            if (entry.isbn.equals(isbn)) {
                entry.title = title;
                return;
            }
        }

        // ISBN 不存在 -> 新增
        buckets[index].add(
            new Entry(isbn, title)
        );

        size++;
    }

    // 搜尋圖書
    public String get(String isbn) {

        int index = getIndex(isbn);

        for (Entry entry : buckets[index]) {

            if (entry.isbn.equals(isbn)) {
                return entry.title;
            }
        }

        return null;
    }

    // 刪除圖書
    public boolean remove(String isbn) {

        int index = getIndex(isbn);

        for (int i = 0;
             i < buckets[index].size();
             i++) {

            Entry entry = buckets[index].get(i);

            if (entry.isbn.equals(isbn)) {

                buckets[index].remove(i);
                size--;

                return true;
            }
        }

        return false;
    }

    // 回傳資料數量
    public int size() {
        return size;
    }

    // 計算 Load Factor
    public double loadFactor() {
        return (double) size / buckets.length;
    }

    // Bucket Report
    public void bucketReport() {

        System.out.println(
            "===== Bucket Report ====="
        );

        for (int i = 0; i < buckets.length; i++) {

            System.out.println(
                "Bucket " + i
                + ": "
                + buckets[i]
            );
        }

        System.out.println(
            "Size = " + size()
        );

        System.out.println(
            "Bucket Count = " + buckets.length
        );

        System.out.printf(
            "Load Factor = %.2f%n",
            loadFactor()
        );
    }

    public static void main(String[] args) {

        BookIsbnHashTable table =
            new BookIsbnHashTable(5);

        // ===== 新增測試 =====

        table.put(
            "978-001",
            "Java Programming"
        );

        table.put(
            "978-002",
            "Data Structures"
        );

        table.put(
            "978-003",
            "Algorithms"
        );

        table.put(
            "978-004",
            "Database Systems"
        );

        System.out.println(
            "=== After Insert ==="
        );

        table.bucketReport();

        // ===== 搜尋測試 =====

        System.out.println();

        System.out.println(
            "=== Search Test ==="
        );

        System.out.println(
            "978-002 = "
            + table.get("978-002")
        );

        System.out.println(
            "978-999 = "
            + table.get("978-999")
        );

        // ===== 更新測試 =====

        System.out.println();

        System.out.println(
            "=== Update Test ==="
        );

        table.put(
            "978-002",
            "Advanced Data Structures"
        );

        System.out.println(
            "978-002 = "
            + table.get("978-002")
        );

        System.out.println(
            "Size = " + table.size()
        );

        // ===== 刪除測試 =====

        System.out.println();

        System.out.println(
            "=== Remove Test ==="
        );

        boolean removed =
            table.remove("978-003");

        System.out.println(
            "Removed 978-003 = "
            + removed
        );

        System.out.println(
            "Search 978-003 = "
            + table.get("978-003")
        );

        System.out.println();

        table.bucketReport();
    }
}