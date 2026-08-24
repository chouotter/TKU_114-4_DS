import java.util.ArrayDeque;
import java.util.Deque;

public class CounterWaitingQueue {

    // 顧客類別
    static class Customer {
        private int number;
        private String name;

        public Customer(int number, String name) {
            this.number = number;
            this.name = name;
        }

        @Override
        public String toString() {
            return number + " - " + name;
        }
    }

    // FIFO 等候隊列
    private Deque<Customer> queue = new ArrayDeque<>();

    // 加入顧客
    public void addCustomer(Customer customer) {
        if (customer == null) {
            System.out.println("顧客資料不可為空");
            return;
        }

        queue.addLast(customer);
        System.out.println("加入等候：" + customer);
    }

    // 查看下一位
    public Customer nextCustomer() {
        if (queue.isEmpty()) {
            System.out.println("目前沒有等候顧客");
            return null;
        }

        return queue.peekFirst();
    }

    // 服務下一位
    public Customer serveNext() {
        if (queue.isEmpty()) {
            System.out.println("目前沒有顧客可以服務");
            return null;
        }

        Customer customer = queue.pollFirst();
        System.out.println("正在服務：" + customer);

        return customer;
    }

    // 顯示等候人數
    public int waitingCount() {
        return queue.size();
    }

    public static void main(String[] args) {

        CounterWaitingQueue counter = new CounterWaitingQueue();

        // 加入三位顧客
        counter.addCustomer(new Customer(1, "Amy"));
        counter.addCustomer(new Customer(2, "Bob"));
        counter.addCustomer(new Customer(3, "Cindy"));

        // 顯示等候人數
        System.out.println("等候人數：" + counter.waitingCount());

        // 查看下一位
        System.out.println("下一位：" + counter.nextCustomer());

        // 服務下一位
        counter.serveNext();

        // 再查看下一位
        System.out.println("下一位：" + counter.nextCustomer());
        System.out.println("等候人數：" + counter.waitingCount());

        // 服務剩餘顧客
        counter.serveNext();
        counter.serveNext();

        // 空 Queue 測試
        counter.serveNext();
        System.out.println("下一位：" + counter.nextCustomer());

        System.out.println("最後等候人數：" + counter.waitingCount());
    }
}