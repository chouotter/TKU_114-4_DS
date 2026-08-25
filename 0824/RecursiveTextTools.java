public class RecursiveTextTools {

    // =========================
    // 1. Reverse
    // =========================
    public static String reverse(String text) {
        if (text == null) {
            return null;
        }

        // Base case
        if (text.length() <= 1) {
            return text;
        }

        return reverse(text.substring(1)) + text.charAt(0);
    }


    // =========================
    // 2. Palindrome
    // 忽略英文大小寫與空白
    // =========================
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        return isPalindromeHelper(text, 0, text.length() - 1);
    }

    private static boolean isPalindromeHelper(
            String text, int left, int right) {

        // 跳過左邊空白
        if (left < right && Character.isWhitespace(text.charAt(left))) {
            return isPalindromeHelper(text, left + 1, right);
        }

        // 跳過右邊空白
        if (left < right && Character.isWhitespace(text.charAt(right))) {
            return isPalindromeHelper(text, left, right - 1);
        }

        // Base case
        if (left >= right) {
            return true;
        }

        char leftChar = Character.toLowerCase(text.charAt(left));
        char rightChar = Character.toLowerCase(text.charAt(right));

        // 左右不同，不是 palindrome
        if (leftChar != rightChar) {
            return false;
        }

        // 繼續往中間比較
        return isPalindromeHelper(text, left + 1, right - 1);
    }


    // =========================
    // 3. Count Character
    // =========================
    public static int countCharacter(String text, char target) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        int count = (text.charAt(0) == target) ? 1 : 0;

        return count + countCharacter(text.substring(1), target);
    }


    // =========================
    // Test
    // =========================
    public static void main(String[] args) {

        // Empty String
        System.out.println("=== Empty String ===");
        System.out.println("Reverse: \"" + reverse("") + "\"");
        System.out.println("Palindrome: " + isPalindrome(""));
        System.out.println("Count 'a': " + countCharacter("", 'a'));

        // Single Character
        System.out.println();
        System.out.println("=== Single Character ===");
        System.out.println("Reverse: " + reverse("A"));
        System.out.println("Palindrome: " + isPalindrome("A"));
        System.out.println("Count 'A': " + countCharacter("A", 'A'));

        // Level
        System.out.println();
        System.out.println("=== Level ===");
        System.out.println("Reverse: " + reverse("Level"));
        System.out.println("Palindrome: " + isPalindrome("Level"));
        System.out.println("Count 'e': " + countCharacter("Level", 'e'));

        // 一般字串
        System.out.println();
        System.out.println("=== General String ===");

        String text = "Hello World";

        System.out.println("Original: " + text);
        System.out.println("Reverse: " + reverse(text));
        System.out.println("Palindrome: " + isPalindrome(text));
        System.out.println("Count 'l': " + countCharacter(text, 'l'));

        // 測試忽略空白與大小寫
        System.out.println();
        System.out.println("=== Ignore Case and Spaces ===");

        String palindromeText = "Never odd or even";

        System.out.println("Text: " + palindromeText);
        System.out.println("Palindrome: "
                + isPalindrome(palindromeText));
    }
}