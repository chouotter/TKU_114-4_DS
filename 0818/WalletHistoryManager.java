class WalletTransaction {

    private int sequence;
    private String type;
    private int amount;

    public WalletTransaction(int sequence, String type, int amount) {
        this.sequence = sequence;
        this.type = type;
        this.amount = amount;
    }

    public int getSequence() {
        return sequence;
    }

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "交易序號：" + sequence
                + "，類型：" + type
                + "，金額：" + amount;
    }
}


class Wallet {

    private String walletId;
    private String owner;
    private int balance;

    // 交易紀錄使用物件陣列
    private WalletTransaction[] transactions;
    private int transactionCount;

    public Wallet(String walletId, String owner,
                  int balance, int capacity) {

        this.walletId = walletId;
        this.owner = owner;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }

        if (capacity > 0) {
            transactions = new WalletTransaction[capacity];
        } else {
            transactions = new WalletTransaction[1];
        }

        transactionCount = 0;
    }

    public String getWalletId() {
        return walletId;
    }

    public String getOwner() {
        return owner;
    }

    public int getBalance() {
        return balance;
    }

    // 檢查交易陣列是否已滿
    public boolean isHistoryFull() {
        return transactionCount >= transactions.length;
    }

    // 新增交易紀錄
    private void addTransaction(String type, int amount) {

        transactionCount++;

        transactions[transactionCount - 1] =
                new WalletTransaction(
                        transactionCount,
                        type,
                        amount
                );
    }

    // 儲值
    public boolean deposit(int amount) {

        if (amount <= 0) {
            return false;
        }

        // 陣列滿了不能修改餘額
        if (isHistoryFull()) {
            return false;
        }

        balance += amount;
        addTransaction("DEPOSIT", amount);

        return true;
    }

    // 付款
    public boolean pay(int amount) {

        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        // 陣列滿了不能修改餘額
        if (isHistoryFull()) {
            return false;
        }

        balance -= amount;
        addTransaction("PAY", amount);

        return true;
    }

    // 退款
    public boolean refund(int amount) {

        if (amount <= 0) {
            return false;
        }

        if (isHistoryFull()) {
            return false;
        }

        balance += amount;
        addTransaction("REFUND", amount);

        return true;
    }

    // 1. 依 sequence 搜尋交易
    public WalletTransaction findTransaction(int sequence) {

        for (int i = 0; i < transactionCount; i++) {

            if (transactions[i].getSequence() == sequence) {
                return transactions[i];
            }
        }

        return null;
    }

    // 2. 計算指定類型的交易總金額
    public int totalByType(String type) {

        if (type == null) {
            return 0;
        }

        int total = 0;

        for (int i = 0; i < transactionCount; i++) {

            if (transactions[i].getType()
                    .equalsIgnoreCase(type)) {

                total += transactions[i].getAmount();
            }
        }

        return total;
    }

    // 3. 轉帳
    public boolean transferTo(Wallet target, int amount) {

        // 目標不能是 null
        if (target == null) {
            return false;
        }

        // 不能轉給自己
        if (this == target) {
            return false;
        }

        // 金額必須大於 0
        if (amount <= 0) {
            return false;
        }

        // 餘額必須足夠
        if (balance < amount) {
            return false;
        }

        /*
         * 非常重要：
         * 來源與目標都必須有交易紀錄空間。
         * 任何一邊滿了，都不能修改餘額。
         */
        if (this.isHistoryFull()
                || target.isHistoryFull()) {

            return false;
        }

        // 全部驗證完成後才修改
        this.balance -= amount;
        target.balance += amount;

        // 來源留下轉出紀錄
        this.addTransaction("TRANSFER_OUT", amount);

        // 目標留下轉入紀錄
        target.addTransaction("TRANSFER_IN", amount);

        return true;
    }

    // 5. 完整 statement
    public String statement() {

        String result = "============================\n";

        result += "Wallet Statement\n";
        result += "錢包編號：" + walletId + "\n";
        result += "持有人：" + owner + "\n";
        result += "目前餘額：" + balance + "\n";

        result += "--- 交易紀錄 ---\n";

        if (transactionCount == 0) {

            result += "目前沒有交易紀錄\n";

        } else {

            for (int i = 0; i < transactionCount; i++) {
                result += transactions[i] + "\n";
            }
        }

        result += "交易筆數：" + transactionCount + "\n";
        result += "============================";

        return result;
    }
}


public class WalletHistoryManager {

    public static void main(String[] args) {

        // 建立兩個錢包
        Wallet wallet1 =
                new Wallet("W001", "王小明", 1000, 10);

        Wallet wallet2 =
                new Wallet("W002", "李小華", 500, 10);


        // 一般交易
        System.out.println("=== 一般交易測試 ===");

        wallet1.deposit(500);
        wallet1.pay(200);
        wallet1.refund(100);


        // 1. findTransaction()
        System.out.println("\n=== 搜尋交易 ===");

        WalletTransaction found =
                wallet1.findTransaction(2);

        if (found != null) {
            System.out.println("找到交易：");
            System.out.println(found);
        } else {
            System.out.println("找不到交易");
        }


        // 測試找不到
        WalletTransaction notFound =
                wallet1.findTransaction(99);

        if (notFound == null) {
            System.out.println("序號 99 找不到交易");
        }


        // 2. totalByType()
        System.out.println("\n=== 交易類型統計 ===");

        System.out.println(
                "DEPOSIT 總金額："
                        + wallet1.totalByType("DEPOSIT")
        );

        System.out.println(
                "PAY 總金額："
                        + wallet1.totalByType("PAY")
        );


        // 3. transferTo()
        System.out.println("\n=== 轉帳測試 ===");

        boolean transferResult =
                wallet1.transferTo(wallet2, 300);

        if (transferResult) {
            System.out.println("轉帳成功");
        } else {
            System.out.println("轉帳失敗");
        }


        // 5. 輸出兩個錢包完整 statement
        System.out.println("\n=== Wallet 1 Statement ===");
        System.out.println(wallet1.statement());

        System.out.println("\n=== Wallet 2 Statement ===");
        System.out.println(wallet2.statement());
    }
}