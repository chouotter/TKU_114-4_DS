import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LoginActivityReport {

    // 每個帳號的登入次數
    private Map<String, Integer> loginCounts;

    // 所有不同的 IP
    private Set<String> uniqueIps;

    public LoginActivityReport() {
        loginCounts = new HashMap<>();
        uniqueIps = new HashSet<>();
    }

    // 新增一筆登入紀錄
    public void recordLogin(String account, String ip) {

        // 更新帳號登入次數
        loginCounts.put(
            account,
            loginCounts.getOrDefault(account, 0) + 1
        );

        // HashSet 自動排除重複 IP
        uniqueIps.add(ip);
    }

    // 查詢某帳號登入次數
    public int getLoginCount(String account) {
        return loginCounts.getOrDefault(account, 0);
    }

    // 查詢不同 IP 數量
    public int getUniqueIpCount() {
        return uniqueIps.size();
    }

    // 輸出異常重複登入
    public void printRepeatedLoginReport() {

        System.out.println(
            "===== Repeated Login Report ====="
        );

        boolean found = false;

        for (Map.Entry<String, Integer> entry
                : loginCounts.entrySet()) {

            if (entry.getValue() > 1) {

                System.out.println(
                    entry.getKey()
                    + " -> "
                    + entry.getValue()
                    + " logins"
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No repeated login found."
            );
        }
    }

    // 輸出完整登入報告
    public void printReport() {

        System.out.println(
            "===== Login Activity Report ====="
        );

        for (Map.Entry<String, Integer> entry
                : loginCounts.entrySet()) {

            System.out.println(
                "Account: "
                + entry.getKey()
                + ", Login Count: "
                + entry.getValue()
            );
        }

        System.out.println();

        System.out.println(
            "Unique IP Count = "
            + getUniqueIpCount()
        );

        System.out.println(
            "Unique IPs = "
            + uniqueIps
        );
    }

    public static void main(String[] args) {

        LoginActivityReport report =
            new LoginActivityReport();

        // 模擬登入紀錄
        report.recordLogin(
            "alice",
            "192.168.1.10"
        );

        report.recordLogin(
            "bob",
            "192.168.1.20"
        );

        report.recordLogin(
            "alice",
            "192.168.1.10"
        );

        report.recordLogin(
            "charlie",
            "192.168.1.30"
        );

        report.recordLogin(
            "bob",
            "192.168.1.40"
        );

        report.recordLogin(
            "alice",
            "192.168.1.50"
        );

        // 完整報告
        report.printReport();

        System.out.println();

        // 重複登入報告
        report.printRepeatedLoginReport();

        System.out.println();

        // 單獨查詢
        System.out.println(
            "Alice login count = "
            + report.getLoginCount("alice")
        );

        System.out.println(
            "David login count = "
            + report.getLoginCount("david")
        );
    }
}