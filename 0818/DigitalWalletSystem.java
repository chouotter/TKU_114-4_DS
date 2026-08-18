class DigitalWallet {

    private String walletId;
    private String owner;
    private int balance;
    private int transactionCount;

    // Constructor
    public DigitalWallet(String walletId, String owner, int balance) {

        if (walletId == null || walletId.trim().isEmpty()) {
            this.walletId = "Unknown";
        } else {
            this.walletId = walletId;
        }

        if (owner == null || owner.trim().isEmpty()) {
            this.owner = "Unknown";
        } else {
            this.owner = owner;
        }

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }

        this.transactionCount = 0;
    }

    // 儲值
    public boolean deposit(int amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;
        return true;
    }

    // 付款
    public boolean pay(int amount) {

        // 金額不合法
        if (amount <= 0) {
            return false;
        }

        // 餘額不足
        if (amount > balance) {
            return false;
        }

        balance -= amount;
        transactionCount++;
        return true;
    }

    // 退款
    public boolean refund(int amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;
        return true;
    }

    public int getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        return "錢包編號：" + walletId
                + "，持有人：" + owner
                + "，餘額：" + balance
                + "，交易次數：" + transactionCount;
    }
}


public class DigitalWalletSystem {

    public static void main(String[] args) {

        DigitalWallet wallet =
                new DigitalWallet("W001", "Sean", 1000);

        System.out.println("=== 初始資料 ===");
        System.out.println(wallet);


        // 1. 正常儲值
        System.out.println("\n=== 測試 1：正常儲值 ===");

        if (wallet.deposit(500)) {
            System.out.println("儲值成功");
        } else {
            System.out.println("儲值失敗");
        }

        System.out.println(wallet);


        // 2. 正常付款
        System.out.println("\n=== 測試 2：正常付款 ===");

        if (wallet.pay(300)) {
            System.out.println("付款成功");
        } else {
            System.out.println("付款失敗");
        }

        System.out.println(wallet);


        // 3. 餘額不足
        System.out.println("\n=== 測試 3：餘額不足 ===");

        if (wallet.pay(5000)) {
            System.out.println("付款成功");
        } else {
            System.out.println("付款失敗：餘額不足");
        }

        System.out.println(wallet);


        // 4. 負數金額
        System.out.println("\n=== 測試 4：負數金額 ===");

        if (wallet.pay(-100)) {
            System.out.println("付款成功");
        } else {
            System.out.println("付款失敗：金額不合法");
        }

        System.out.println(wallet);


        // 5. 退款
        System.out.println("\n=== 測試 5：退款 ===");

        if (wallet.refund(200)) {
            System.out.println("退款成功");
        } else {
            System.out.println("退款失敗");
        }

        System.out.println(wallet);


        // 最後統計
        System.out.println("\n=== 最終統計 ===");
        System.out.println("最終餘額：" + wallet.getBalance());
        System.out.println("成功交易次數："
                + wallet.getTransactionCount());
    }
}