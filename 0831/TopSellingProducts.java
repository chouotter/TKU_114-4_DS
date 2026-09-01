import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TopSellingProducts {

    static class Product {
        String id;
        int sales;

        public Product(String id, int sales) {
            this.id = id;
            this.sales = sales;
        }

        @Override
        public String toString() {
            return "Product{" +
                    "id='" + id + '\'' +
                    ", sales=" + sales +
                    '}';
        }
    }

    // 找出銷量最高的 Top-K 商品
    public static List<Product> topK(
            List<Product> products, int k) {

        // 1. 合併相同商品 id 的銷量
        Map<String, Integer> salesMap = new HashMap<>();

        for (Product product : products) {
            salesMap.put(
                    product.id,
                    salesMap.getOrDefault(product.id, 0)
                            + product.sales
            );
        }

        // 2. 建立 PriorityQueue
        // 銷量高的優先
        // 銷量相同時 id 字典序小的優先
        PriorityQueue<Product> queue =
                new PriorityQueue<>((a, b) -> {

                    if (a.sales != b.sales) {
                        return Integer.compare(
                                b.sales,
                                a.sales
                        );
                    }

                    return a.id.compareTo(b.id);
                });

        // 3. 把合併後的商品放入 PriorityQueue
        for (Map.Entry<String, Integer> entry
                : salesMap.entrySet()) {

            queue.offer(
                    new Product(
                            entry.getKey(),
                            entry.getValue()
                    )
            );
        }

        // 4. 取出前 K 筆
        List<Product> result = new ArrayList<>();

        int count = Math.min(k, queue.size());

        for (int i = 0; i < count; i++) {
            result.add(queue.poll());
        }

        return result;
    }

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("A001", 100));
        products.add(new Product("B002", 300));
        products.add(new Product("C003", 200));
        products.add(new Product("A001", 250));
        products.add(new Product("D004", 500));
        products.add(new Product("B002", 150));
        products.add(new Product("E005", 450));
        products.add(new Product("F006", 100));
        products.add(new Product("C003", 250));
        products.add(new Product("G007", 50));

        int k = 5;

        System.out.println("=== 原始銷售資料 ===");

        for (Product product : products) {
            System.out.println(product);
        }

        System.out.println();
        System.out.println(
                "=== Top-" + k + " 熱門商品 ==="
        );

        List<Product> result = topK(products, k);

        int rank = 1;

        for (Product product : result) {
            System.out.println(
                    rank + ". " + product
            );

            rank++;
        }
    }
}