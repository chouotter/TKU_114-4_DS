import java.util.ArrayDeque;
import java.util.Deque;

public class BrowserBackStack {

    // 瀏覽歷程
    private Deque<String> history = new ArrayDeque<>();

    // 訪問新頁面
    public void visit(String page) {
        if (page == null || page.trim().isEmpty()) {
            System.out.println("頁面不可為空");
            return;
        }

        history.push(page);
        System.out.println("Visit: " + page);
    }

    // 返回上一頁
    public void back() {
        if (history.isEmpty()) {
            System.out.println("沒有可以返回的頁面");
            return;
        }

        // 移除目前頁面
        history.pop();

        if (history.isEmpty()) {
            System.out.println("已經沒有上一頁");
        } else {
            System.out.println("Back to: " + history.peek());
        }
    }

    // 顯示目前頁面
    public String current() {
        if (history.isEmpty()) {
            return null;
        }

        return history.peek();
    }

    public static void main(String[] args) {

        BrowserBackStack browser = new BrowserBackStack();

        // 測試 1
        browser.visit("Google");

        // 測試 2
        browser.visit("YouTube");

        // 測試 3
        browser.visit("GitHub");

        // 測試 4
        System.out.println("Current: " + browser.current());

        // 測試 5
        browser.back();

        // 測試 6
        System.out.println("Current: " + browser.current());

        // 額外測試連續返回
        browser.back();
        browser.back();

        // 空 Stack 測試，不應發生例外
        browser.back();

        System.out.println("Current: " + browser.current());
    }
}