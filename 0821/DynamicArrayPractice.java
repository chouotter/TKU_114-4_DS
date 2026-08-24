public class DynamicArrayPractice {

    static class DynamicArray<T> {

        private Object[] data;
        private int size;

        // 預設容量
        public DynamicArray() {
            data = new Object[2];
            size = 0;
        }

        // 尾端新增
        public void add(T value) {
            ensureCapacity();

            data[size] = value;
            size++;
        }

        // 指定位置插入
        public void add(int index, T value) {
            // 插入時 index 可以等於 size
            if (index < 0 || index > size) {
                throw new IndexOutOfBoundsException(
                    "index = " + index + ", size = " + size
                );
            }

            ensureCapacity();

            // 元素往右移
            for (int i = size; i > index; i--) {
                data[i] = data[i - 1];
            }

            data[index] = value;
            size++;
        }

        // 取得指定位置資料
        @SuppressWarnings("unchecked")
        public T get(int index) {
            checkIndex(index);

            return (T) data[index];
        }

        // 修改指定位置，回傳舊值
        @SuppressWarnings("unchecked")
        public T set(int index, T value) {
            checkIndex(index);

            T oldValue = (T) data[index];
            data[index] = value;

            return oldValue;
        }

        // 刪除指定位置，回傳被刪除的值
        @SuppressWarnings("unchecked")
        public T remove(int index) {
            checkIndex(index);

            T removedValue = (T) data[index];

            // 後面的元素往左移
            for (int i = index; i < size - 1; i++) {
                data[i] = data[i + 1];
            }

            size--;

            // 最後一個無效位置設為 null
            data[size] = null;

            return removedValue;
        }

        // 目前元素數量
        public int size() {
            return size;
        }

        // 目前底層陣列容量
        public int capacity() {
            return data.length;
        }

        // 檢查 get、set、remove 使用的 index
        private void checkIndex(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException(
                    "index = " + index + ", size = " + size
                );
            }
        }

        // 容量不足時擴充兩倍
        private void ensureCapacity() {
            if (size < data.length) {
                return;
            }

            Object[] newData = new Object[data.length * 2];

            for (int i = 0; i < size; i++) {
                newData[i] = data[i];
            }

            data = newData;

            System.out.println(
                "容量擴充為：" + data.length
            );
        }

        // 顯示內容，方便測試
        public void print() {
            System.out.print("[");

            for (int i = 0; i < size; i++) {
                System.out.print(data[i]);

                if (i < size - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }

    public static void main(String[] args) {

        // =========================
        // String 測試
        // =========================
        System.out.println("===== String DynamicArray =====");

        DynamicArray<String> strings = new DynamicArray<>();

        strings.add("Apple");
        strings.add("Banana");

        System.out.println("size = " + strings.size());
        System.out.println("capacity = " + strings.capacity());

        // 觸發容量擴充 2 -> 4
        strings.add("Orange");

        strings.print();

        System.out.println("size = " + strings.size());
        System.out.println("capacity = " + strings.capacity());

        // 指定位置插入
        strings.add(1, "Grape");
        strings.print();

        // get
        System.out.println("get(2) = " + strings.get(2));

        // set
        String oldValue = strings.set(2, "Mango");
        System.out.println("set 前的值 = " + oldValue);
        strings.print();

        // remove
        String removed = strings.remove(1);
        System.out.println("刪除 = " + removed);
        strings.print();

        // =========================
        // Integer 測試
        // =========================
        System.out.println();
        System.out.println("===== Integer DynamicArray =====");

        DynamicArray<Integer> numbers = new DynamicArray<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        numbers.print();

        numbers.add(2, 25);
        numbers.print();

        System.out.println("remove(1) = " + numbers.remove(1));
        numbers.print();

        System.out.println("size = " + numbers.size());
        System.out.println("capacity = " + numbers.capacity());

        // =========================
        // 錯誤 index 測試
        // =========================
        System.out.println();
        System.out.println("===== Index 測試 =====");

        // index = -1
        try {
            numbers.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("測試 index -1：" + e.getMessage());
        }

        // index = size
        try {
            numbers.get(numbers.size());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("測試 index size：" + e.getMessage());
        }

        // =========================
        // 空結構刪除測試
        // =========================
        System.out.println();
        System.out.println("===== 空結構刪除測試 =====");

        DynamicArray<String> empty = new DynamicArray<>();

        try {
            empty.remove(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("空結構刪除：" + e.getMessage());
        }
    }
}