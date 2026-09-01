import java.util.ArrayList;
import java.util.List;

public class CollisionBucketReport {

    public static void printBucketReport(int[] keys, int bucketCount) {

        if (bucketCount <= 0) {
            System.out.println("Bucket count must be greater than 0.");
            return;
        }

        // 建立 buckets
        List<List<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i < bucketCount; i++) {
            buckets.add(new ArrayList<>());
        }

        // 將 key 放入對應 bucket
        if (keys != null) {
            for (int key : keys) {

                // 正確處理負數 key
                int bucketIndex = Math.floorMod(key, bucketCount);

                buckets.get(bucketIndex).add(key);
            }
        }

        int totalCollisions = 0;
        int longestChain = 0;

        System.out.println("=== Bucket Report ===");

        for (int i = 0; i < buckets.size(); i++) {

            List<Integer> bucket = buckets.get(i);

            System.out.println(
                    "Bucket " + i + ": " + bucket
            );

            // 一個 bucket 如果有 n 個 key
            // collision 數量為 n - 1
            if (bucket.size() > 1) {
                totalCollisions += bucket.size() - 1;
            }

            // 更新最長 chain
            if (bucket.size() > longestChain) {
                longestChain = bucket.size();
            }
        }

        System.out.println();
        System.out.println(
                "Collision count: " + totalCollisions
        );

        System.out.println(
                "Longest chain: " + longestChain
        );
    }

    public static void main(String[] args) {

        int[] keys = {
                10, 15, 20, 25, 30,
                -5, 10, 7
        };

        int bucketCount = 5;

        System.out.println("=== Normal Test ===");
        printBucketReport(keys, bucketCount);

        System.out.println();

        System.out.println("=== Empty Input Test ===");
        printBucketReport(new int[]{}, bucketCount);

        System.out.println();

        System.out.println("=== Null Input Test ===");
        printBucketReport(null, bucketCount);
    }
}