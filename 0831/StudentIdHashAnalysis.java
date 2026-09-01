public class StudentIdHashAnalysis {

    static class AnalysisResult {
        int bucketCount;
        int[] bucketSizes;
        int totalStudents;
        int collisions;
        int maxChain;
        double averageChain;

        public AnalysisResult(
                int bucketCount,
                int[] bucketSizes,
                int totalStudents,
                int collisions,
                int maxChain,
                double averageChain) {

            this.bucketCount = bucketCount;
            this.bucketSizes = bucketSizes;
            this.totalStudents = totalStudents;
            this.collisions = collisions;
            this.maxChain = maxChain;
            this.averageChain = averageChain;
        }
    }

    // Hash function
    private static int hash(int studentId, int bucketCount) {
        return Math.floorMod(studentId, bucketCount);
    }

    // 分析指定 bucket count
    public static AnalysisResult analyze(
            int[] studentIds,
            int bucketCount) {

        if (bucketCount <= 0) {
            throw new IllegalArgumentException(
                    "bucketCount must be greater than 0."
            );
        }

        int[] bucketSizes = new int[bucketCount];

        int collisions = 0;
        int maxChain = 0;

        // 將每個學號放到對應 bucket
        for (int studentId : studentIds) {

            int index = hash(studentId, bucketCount);

            // bucket 原本已經有資料
            // 代表這次加入發生 collision
            if (bucketSizes[index] > 0) {
                collisions++;
            }

            bucketSizes[index]++;

            if (bucketSizes[index] > maxChain) {
                maxChain = bucketSizes[index];
            }
        }

        // 平均 chain 長度
        double averageChain;

        if (bucketCount == 0) {
            averageChain = 0.0;
        } else {
            averageChain =
                    (double) studentIds.length / bucketCount;
        }

        return new AnalysisResult(
                bucketCount,
                bucketSizes,
                studentIds.length,
                collisions,
                maxChain,
                averageChain
        );
    }

    // 輸出分析報告
    public static void printReport(AnalysisResult result) {

        System.out.println(
                "=== Bucket Count = "
                        + result.bucketCount
                        + " ==="
        );

        for (int i = 0;
             i < result.bucketSizes.length;
             i++) {

            System.out.println(
                    "bucket[" + i + "] = "
                            + result.bucketSizes[i]
            );
        }

        System.out.println(
                "Total students = "
                        + result.totalStudents
        );

        System.out.println(
                "Total collisions = "
                        + result.collisions
        );

        System.out.println(
                "Max chain length = "
                        + result.maxChain
        );

        System.out.printf(
                "Average chain length = %.2f%n",
                result.averageChain
        );
    }

    // 比較兩個結果
    public static void compare(
            AnalysisResult a,
            AnalysisResult b) {

        System.out.println();
        System.out.println("=== 比較結果 ===");

        System.out.println(
                "Bucket count: "
                        + a.bucketCount
                        + " vs "
                        + b.bucketCount
        );

        System.out.println(
                "Collisions: "
                        + a.collisions
                        + " vs "
                        + b.collisions
        );

        System.out.println(
                "Max chain: "
                        + a.maxChain
                        + " vs "
                        + b.maxChain
        );

        System.out.printf(
                "Average chain: %.2f vs %.2f%n",
                a.averageChain,
                b.averageChain
        );

        System.out.println();

        if (a.collisions < b.collisions) {

            System.out.println(
                    "Bucket count "
                            + a.bucketCount
                            + " 的 collision 較少。"
            );

        } else if (b.collisions < a.collisions) {

            System.out.println(
                    "Bucket count "
                            + b.bucketCount
                            + " 的 collision 較少。"
            );

        } else {

            System.out.println(
                    "兩種 bucket count 的 collision 次數相同。"
            );
        }
    }

    public static void main(String[] args) {

        // 測試學號
        int[] studentIds = {
                410001,
                410006,
                410011,
                410016,
                410021,
                410026,
                410031,
                410036,
                410041,
                410046,
                410051,
                410056,
                410061,
                410066,
                410071,
                410076,
                410081,
                410086,
                410091,
                410096
        };

        System.out.println("學生人數："
                + studentIds.length);

        System.out.println();

        // 第一種 bucket count
        AnalysisResult result5 =
                analyze(studentIds, 5);

        printReport(result5);

        System.out.println();

        // 第二種 bucket count
        AnalysisResult result11 =
                analyze(studentIds, 11);

        printReport(result11);

        // 比較
        compare(result5, result11);
    }
}