class Account {

    private String accountId;
    private String owner;
    private int balance;

    public Account(String accountId, String owner, int balance) {
        this.accountId = accountId;
        this.owner = owner;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    public String getAccountId() {
        return accountId;
    }

    public String getOwner() {
        return owner;
    }

    public int getBalance() {
        return balance;
    }

    // 扣款
    public boolean withdraw(int amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    // 存款
    public boolean deposit(int amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        return true;
    }

    @Override
    public String toString() {
        return "帳戶：" + accountId
                + "，持有人：" + owner
                + "，餘額：" + balance;
    }
}


class TransferService {

    public boolean transfer(Account source, Account target, int amount) {

        // 1. 來源與目標不能是 null
        if (source == null || target == null) {
            return false;
        }

        // 2. 不能轉帳給同一個物件
        if (source == target) {
            return false;
        }

        // 3. 金額必須大於 0
        if (amount <= 0) {
            return false;
        }

        // 4. 來源帳戶餘額必須足夠
        if (source.getBalance() < amount) {
            return false;
        }

        // 所有驗證成功後才修改帳戶
        source.withdraw(amount);
        target.deposit(amount);

        return true;
    }
}


public class AccountTransferService {

    public static void main(String[] args) {

        Account account1 =
                new Account("A001", "王小明", 1000);

        Account account2 =
                new Account("A002", "李小華", 500);

        TransferService service =
                new TransferService();


        // 初始資料
        System.out.println("=== 初始帳戶 ===");
        System.out.println(account1);
        System.out.println(account2);


        // 1. 成功轉帳
        System.out.println("\n=== 測試 1：成功轉帳 ===");

        boolean result1 =
                service.transfer(account1, account2, 300);

        System.out.println("轉帳結果：" + result1);
        System.out.println(account1);
        System.out.println(account2);


        // 2. 餘額不足
        System.out.println("\n=== 測試 2：餘額不足 ===");

        boolean result2 =
                service.transfer(account1, account2, 5000);

        System.out.println("轉帳結果：" + result2);
        System.out.println(account1);
        System.out.println(account2);


        // 3. 同帳戶轉帳
        System.out.println("\n=== 測試 3：同帳戶轉帳 ===");

        boolean result3 =
                service.transfer(account1, account1, 100);

        System.out.println("轉帳結果：" + result3);
        System.out.println(account1);


        // 4. null 目標
        System.out.println("\n=== 測試 4：null 目標 ===");

        boolean result4 =
                service.transfer(account1, null, 100);

        System.out.println("轉帳結果：" + result4);
        System.out.println(account1);
        System.out.println(account2);
    }
}