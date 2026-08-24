import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class WordIndexSystem {

    public static void main(String[] args) {

        // 程式內建句子陣列
        String[] sentences = {
                "Java is easy, Java is powerful.",
                "Python is easy, but Java is popular.",
                "Programming is fun, and programming is useful."
        };

        // Map：統計每個單字出現次數
        Map<String, Integer> wordCount = new HashMap<>();

        // Set：保存不重複單字
        Set<String> uniqueWords = new HashSet<>();

        // 處理每一句
        for (String sentence : sentences) {

            // 忽略大小寫
            sentence = sentence.toLowerCase();

            // 移除句點與逗號
            sentence = sentence.replace(".", "");
            sentence = sentence.replace(",", "");

            // 依空白切割
            String[] words = sentence.split("\\s+");

            for (String word : words) {

                if (word.isEmpty()) {
                    continue;
                }

                // 加入 Set
                uniqueWords.add(word);

                // Map 統計次數
                if (wordCount.containsKey(word)) {
                    wordCount.put(
                            word,
                            wordCount.get(word) + 1
                    );
                } else {
                    wordCount.put(word, 1);
                }
            }
        }

        // 顯示原始句子
        System.out.println("=== 原始句子 ===");

        for (String sentence : sentences) {
            System.out.println(sentence);
        }

        // 顯示所有不重複單字
        System.out.println("\n=== 不重複單字 ===");

        for (String word : uniqueWords) {
            System.out.println(word);
        }

        System.out.println(
                "不重複單字數量：" + uniqueWords.size()
        );

        // 顯示所有單字統計
        System.out.println("\n=== 單字次數統計 ===");

        for (Map.Entry<String, Integer> entry
                : wordCount.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + "："
                            + entry.getValue()
                            + " 次"
            );
        }

        // 顯示至少出現兩次
        System.out.println("\n=== 出現至少兩次的單字 ===");

        for (Map.Entry<String, Integer> entry
                : wordCount.entrySet()) {

            if (entry.getValue() >= 2) {
                System.out.println(
                        entry.getKey()
                                + "："
                                + entry.getValue()
                                + " 次"
                );
            }
        }
    }
}