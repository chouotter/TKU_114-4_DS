import java.util.ArrayList;
import java.util.List;

public class MaxHeapInsertTrace {

    static class MaxHeap {
        private final List<Integer> heap = new ArrayList<>();

        // 加入新元素
        public void add(int value) {
            heap.add(value);

            // 新元素的位置
            int index = heap.size() - 1;

            // 往上調整，維持 Max Heap
            while (index > 0) {
                int parentIndex = (index - 1) / 2;

                // 如果 parent 已經 >= child，就符合 Max Heap
                if (heap.get(parentIndex) >= heap.get(index)) {
                    break;
                }

                // parent 比 child 小，交換
                swap(parentIndex, index);

                // 繼續往上檢查
                index = parentIndex;
            }
        }

        // 查看最大值
        public int peekMax() {
            if (heap.isEmpty()) {
                throw new IllegalStateException("Heap is empty");
            }

            return heap.get(0);
        }

        // 回傳目前 Heap 的快照
        public List<Integer> snapshot() {
            return new ArrayList<>(heap);
        }

        // 交換兩個位置
        private void swap(int i, int j) {
            int temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
    }

    public static void main(String[] args) {

        MaxHeap heap = new MaxHeap();

        int[] data = {25, 40, 10, 50, 30, 50};

        for (int value : data) {
            heap.add(value);

            System.out.println(
                "add " + value + " -> " + heap.snapshot()
            );
        }

        System.out.println();
        System.out.println("Max = " + heap.peekMax());
        System.out.println("Final Heap = " + heap.snapshot());
        System.out.println("Root is 50: " + (heap.peekMax() == 50));
    }
}