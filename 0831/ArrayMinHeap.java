import java.util.Arrays;

public class ArrayMinHeap {

    private int[] heap;
    private int size;

    public ArrayMinHeap() {
        heap = new int[4];
        size = 0;
    }

    // 加入元素
    public void add(int value) {

        // 容量不足時擴充為兩倍
        ensureCapacity();

        // 先放到最後面
        heap[size] = value;
        size++;

        // 往上調整
        heapifyUp(size - 1);
    }

    // 移除並回傳最小值
    public int remove() {

        if (size == 0) {
            throw new IllegalStateException("Heap is empty.");
        }

        int min = heap[0];

        // 最後一個元素移到 root
        heap[0] = heap[size - 1];
        size--;

        // 往下調整
        if (size > 0) {
            heapifyDown(0);
        }

        return min;
    }

    // 查看最小值
    public int peek() {

        if (size == 0) {
            throw new IllegalStateException("Heap is empty.");
        }

        return heap[0];
    }

    // 回傳目前 Heap 的內容
    public int[] snapshot() {
        return Arrays.copyOf(heap, size);
    }

    // 目前元素數量
    public int size() {
        return size;
    }

    // 是否為空
    public boolean isEmpty() {
        return size == 0;
    }

    // 容量不足時擴充兩倍
    private void ensureCapacity() {

        if (size == heap.length) {

            int oldCapacity = heap.length;
            int newCapacity = oldCapacity * 2;

            heap = Arrays.copyOf(heap, newCapacity);

            System.out.println(
                    "容量擴充：" +
                    oldCapacity +
                    " -> " +
                    newCapacity
            );
        }
    }

    // 往上調整
    private void heapifyUp(int index) {

        while (index > 0) {

            int parentIndex = (index - 1) / 2;

            // 已符合 Min Heap
            if (heap[parentIndex] <= heap[index]) {
                break;
            }

            swap(parentIndex, index);

            index = parentIndex;
        }
    }

    // 往下調整
    private void heapifyDown(int index) {

        while (true) {

            int leftIndex = index * 2 + 1;
            int rightIndex = index * 2 + 2;

            int smallestIndex = index;

            // 比較左子節點
            if (leftIndex < size &&
                    heap[leftIndex] < heap[smallestIndex]) {

                smallestIndex = leftIndex;
            }

            // 比較右子節點
            if (rightIndex < size &&
                    heap[rightIndex] < heap[smallestIndex]) {

                smallestIndex = rightIndex;
            }

            // 已經符合 Min Heap
            if (smallestIndex == index) {
                break;
            }

            swap(index, smallestIndex);

            index = smallestIndex;
        }
    }

    // 交換
    private void swap(int i, int j) {

        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public static void main(String[] args) {

        ArrayMinHeap minHeap =
                new ArrayMinHeap();

        // 至少 20 筆測試資料
        int[] data = {
                50, 30, 70, 10, 40,
                60, 80, 5, 20, 35,
                45, 55, 65, 75, 85,
                1, 15, 25, 90, 100
        };

        System.out.println("=== 加入資料 ===");

        for (int value : data) {

            minHeap.add(value);

            System.out.println(
                    "add " + value +
                    " -> " +
                    Arrays.toString(minHeap.snapshot())
            );
        }

        System.out.println();

        System.out.println(
                "目前元素數量：" + minHeap.size()
        );

        System.out.println(
                "目前最小值：" + minHeap.peek()
        );

        System.out.println();

        System.out.println("=== 依序移除 ===");

        while (!minHeap.isEmpty()) {

            int value = minHeap.remove();

            System.out.println(
                    "remove " + value +
                    " -> " +
                    Arrays.toString(minHeap.snapshot())
            );
        }

        System.out.println();

        System.out.println("=== 測試空 Heap ===");

        try {
            minHeap.peek();
        } catch (IllegalStateException e) {
            System.out.println(
                    "peek error: " + e.getMessage()
            );
        }

        try {
            minHeap.remove();
        } catch (IllegalStateException e) {
            System.out.println(
                    "remove error: " + e.getMessage()
            );
        }
    }
}