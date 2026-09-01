import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class HeapPropertyValidator {

    // 判斷是否為 Min Heap
    public static boolean isMinHeap(List<Integer> heap) {

        if (heap == null) {
            return false;
        }

        int n = heap.size();

        // 只需要檢查有 child 的節點
        for (int parent = 0; parent < n / 2; parent++) {

            int left = parent * 2 + 1;
            int right = parent * 2 + 2;

            // 檢查 left child
            if (left < n &&
                    heap.get(parent) > heap.get(left)) {
                return false;
            }

            // 檢查 right child
            if (right < n &&
                    heap.get(parent) > heap.get(right)) {
                return false;
            }
        }

        return true;
    }

    // 判斷是否為 Max Heap
    public static boolean isMaxHeap(List<Integer> heap) {

        if (heap == null) {
            return false;
        }

        int n = heap.size();

        // 只需要檢查有 child 的節點
        for (int parent = 0; parent < n / 2; parent++) {

            int left = parent * 2 + 1;
            int right = parent * 2 + 2;

            // 檢查 left child
            if (left < n &&
                    heap.get(parent) < heap.get(left)) {
                return false;
            }

            // 檢查 right child
            if (right < n &&
                    heap.get(parent) < heap.get(right)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        List<Integer> minHeap =
                Arrays.asList(10, 20, 15, 30, 40, 25);

        List<Integer> maxHeap =
                Arrays.asList(50, 40, 45, 20, 30, 10);

        List<Integer> invalid =
                Arrays.asList(10, 50, 20, 5);

        List<Integer> empty =
                Collections.emptyList();

        List<Integer> single =
                Collections.singletonList(100);

        System.out.println("=== Min Heap Test ===");
        System.out.println(
                minHeap + " -> " + isMinHeap(minHeap)
        );

        System.out.println();
        System.out.println("=== Max Heap Test ===");
        System.out.println(
                maxHeap + " -> " + isMaxHeap(maxHeap)
        );

        System.out.println();
        System.out.println("=== Invalid Test ===");
        System.out.println(
                invalid + " is Min Heap -> "
                        + isMinHeap(invalid)
        );
        System.out.println(
                invalid + " is Max Heap -> "
                        + isMaxHeap(invalid)
        );

        System.out.println();
        System.out.println("=== Special Cases ===");
        System.out.println(
                "null is Min Heap -> " + isMinHeap(null)
        );
        System.out.println(
                "null is Max Heap -> " + isMaxHeap(null)
        );
        System.out.println(
                "empty is Min Heap -> " + isMinHeap(empty)
        );
        System.out.println(
                "empty is Max Heap -> " + isMaxHeap(empty)
        );
        System.out.println(
                "single is Min Heap -> " + isMinHeap(single)
        );
        System.out.println(
                "single is Max Heap -> " + isMaxHeap(single)
        );
    }
}