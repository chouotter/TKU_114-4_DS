import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class LowestKPriceTracker {

    public static List<Integer> lowestKPrices(
            List<Integer> prices, int k) {

        List<Integer> result = new ArrayList<>();

        // k <= 0，直接回傳 empty List
        if (k <= 0) {
            return result;
        }

        // 輸入為 null，也回傳 empty List
        if (prices == null) {
            return result;
        }

        // Max Heap
        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        for (Integer price : prices) {

            // 忽略 null
            if (price == null) {
                continue;
            }

            // 忽略負數
            if (price < 0) {
                continue;
            }

            // Heap 還沒滿
            if (maxHeap.size() < k) {
                maxHeap.offer(price);
            }

            // Heap 已滿，而且目前價格比 Heap 最大值更小
            else if (price < maxHeap.peek()) {
                maxHeap.poll();
                maxHeap.offer(price);
            }
        }

        // Heap 內容放入結果
        result.addAll(maxHeap);

        // 結果依價格遞增排列
        Collections.sort(result);

        return result;
    }

    public static void main(String[] args) {

        List<Integer> prices = new ArrayList<>();

        prices.add(120);
        prices.add(50);
        prices.add(null);
        prices.add(80);
        prices.add(-10);
        prices.add(30);
        prices.add(60);
        prices.add(20);
        prices.add(50);

        System.out.println("Original prices:");
        System.out.println(prices);

        System.out.println();

        System.out.println("Lowest 3 prices:");
        System.out.println(lowestKPrices(prices, 3));

        System.out.println();

        System.out.println("Lowest 5 prices:");
        System.out.println(lowestKPrices(prices, 5));

        System.out.println();

        System.out.println("K = 0:");
        System.out.println(lowestKPrices(prices, 0));

        System.out.println();

        System.out.println("Null input:");
        System.out.println(lowestKPrices(null, 3));
    }
}