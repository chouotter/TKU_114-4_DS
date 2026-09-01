import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class IntegerMinHeap {

    private final List<Integer> heap = new ArrayList<>();

    // 加入元素
    public void add(int value) {
        heap.add(value);

        int index = heap.size() - 1;

        // 往上調整
        while (index > 0) {
            int parentIndex = (index - 1) / 2;

            // Parent <= Child，已符合 Min Heap
            if (heap.get(parentIndex) <= heap.get(index)) {
                break;
            }

            swap(parentIndex, index);
            index = parentIndex;
        }
    }

    // 查看最小值
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        return heap.get(0);
    }

    // 移除最小值
    public int removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int min = heap.get(0);

        // 取出最後一個元素
        int last = heap.remove(heap.size() - 1);

        // 如果移除後還有元素
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }

        return min;
    }

    // 回傳元素數量
    public int size() {
        return heap.size();
    }

    // 判斷是否為空
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    // 往下調整
    private void siftDown(int index) {

        while (true) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int smallest = index;

            // 找出 parent、left、right 中最小的
            if (left < heap.size()
                    && heap.get(left) < heap.get(smallest)) {
                smallest = left;
            }

            if (right < heap.size()
                    && heap.get(right) < heap.get(smallest)) {
                smallest = right;
            }

            // 已經符合 Min Heap
            if (smallest == index) {
                break;
            }

            swap(index, smallest);
            index = smallest;
        }
    }

    // 交換元素
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public static void main(String[] args) {

        IntegerMinHeap heap = new IntegerMinHeap();

        int[] data = {40, 10, 30, 5, 20, 15, 5};

        System.out.println("=== Add Test ===");

        for (int value : data) {
            heap.add(value);
            System.out.println(
                "add " + value
                + ", peek = " + heap.peek()
                + ", size = " + heap.size()
            );
        }

        System.out.println();
        System.out.println("=== Remove Test ===");

        int previous = Integer.MIN_VALUE;
        boolean nonDecreasing = true;

        while (!heap.isEmpty()) {
            int current = heap.removeMin();

            System.out.println("removeMin = " + current);

            if (current < previous) {
                nonDecreasing = false;
            }

            previous = current;
        }

        System.out.println();
        System.out.println(
            "Non-decreasing order: " + nonDecreasing
        );

        System.out.println();
        System.out.println("=== Empty Heap Test ===");

        try {
            heap.peek();
        } catch (NoSuchElementException e) {
            System.out.println(
                "peek exception: " + e.getMessage()
            );
        }

        try {
            heap.removeMin();
        } catch (NoSuchElementException e) {
            System.out.println(
                "removeMin exception: " + e.getMessage()
            );
        }
    }
}