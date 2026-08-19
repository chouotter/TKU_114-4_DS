// ==================== Pricing Policy ====================

interface PricingPolicy {
    int calculatePrice(int originalPrice);
}


// 原價
class RegularPricing implements PricingPolicy {

    @Override
    public int calculatePrice(int originalPrice) {
        return originalPrice;
    }
}


// VIP 八五折
class VipPricing implements PricingPolicy {

    @Override
    public int calculatePrice(int originalPrice) {
        return (int) Math.round(originalPrice * 0.85);
    }
}


// 滿 2000 折 300
class FullReductionPricing implements PricingPolicy {

    @Override
    public int calculatePrice(int originalPrice) {
        if (originalPrice >= 2000) {
            return originalPrice - 300;
        }

        return originalPrice;
    }
}


// ==================== Notification Channel ====================

interface NotificationChannel {
    boolean send(String receiver, String message);
}


// Email
class EmailNotification implements NotificationChannel {

    @Override
    public boolean send(String receiver, String message) {

        if (receiver == null || receiver.trim().isEmpty()) {
            System.out.println("[Email] 發送失敗：receiver 不可為空");
            return false;
        }

        if (message == null || message.trim().isEmpty()) {
            System.out.println("[Email] 發送失敗：message 不可為空");
            return false;
        }

        System.out.println("[Email]");
        System.out.println("寄給：" + receiver);
        System.out.println("內容：" + message);

        return true;
    }
}


// SMS
class SmsNotification implements NotificationChannel {

    @Override
    public boolean send(String receiver, String message) {

        if (receiver == null || receiver.trim().isEmpty()) {
            System.out.println("[SMS] 發送失敗：receiver 不可為空");
            return false;
        }

        if (message == null || message.trim().isEmpty()) {
            System.out.println("[SMS] 發送失敗：message 不可為空");
            return false;
        }

        System.out.println("[SMS]");
        System.out.println("傳送給：" + receiver);
        System.out.println("內容：" + message);

        return true;
    }
}


// Console
class ConsoleNotification implements NotificationChannel {

    @Override
    public boolean send(String receiver, String message) {

        if (receiver == null || receiver.trim().isEmpty()) {
            System.out.println("[Console] 發送失敗：receiver 不可為空");
            return false;
        }

        if (message == null || message.trim().isEmpty()) {
            System.out.println("[Console] 發送失敗：message 不可為空");
            return false;
        }

        System.out.println("[Console]");
        System.out.println("接收者：" + receiver);
        System.out.println("內容：" + message);

        return true;
    }
}


// ==================== Checkout Result ====================

class CheckoutResult {

    private String orderId;
    private int originalPrice;
    private int finalPrice;
    private boolean notificationStatus;

    public CheckoutResult(
            String orderId,
            int originalPrice,
            int finalPrice,
            boolean notificationStatus) {

        this.orderId = orderId;
        this.originalPrice = originalPrice;
        this.finalPrice = finalPrice;
        this.notificationStatus = notificationStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public int getOriginalPrice() {
        return originalPrice;
    }

    public int getFinalPrice() {
        return finalPrice;
    }

    public boolean isNotificationStatus() {
        return notificationStatus;
    }

    public void printResult() {

        System.out.println("訂單編號：" + orderId);
        System.out.println("原始價格：" + originalPrice);
        System.out.println("最終價格：" + finalPrice);

        System.out.println(
                "通知狀態：" +
                (notificationStatus ? "成功" : "失敗")
        );
    }
}


// ==================== Checkout Service ====================

class CheckoutService {

    private PricingPolicy pricingPolicy;
    private NotificationChannel notificationChannel;

    public CheckoutService(
            PricingPolicy pricingPolicy,
            NotificationChannel notificationChannel) {

        this.pricingPolicy = pricingPolicy;
        this.notificationChannel = notificationChannel;
    }


    public CheckoutResult checkout(
            String orderId,
            int originalPrice,
            String receiver) {

        // 負數價格轉為 0
        if (originalPrice < 0) {
            originalPrice = 0;
        }

        // 使用 PricingPolicy 計算價格
        int finalPrice =
                pricingPolicy.calculatePrice(originalPrice);

        String message =
                "訂單 " + orderId +
                " 結帳完成，金額：" +
                finalPrice + " 元";

        // 使用 NotificationChannel 發送通知
        boolean notificationStatus =
                notificationChannel.send(receiver, message);

        // 回傳完整結果
        return new CheckoutResult(
                orderId,
                originalPrice,
                finalPrice,
                notificationStatus
        );
    }
}


// ==================== Main ====================

public class FlexibleCheckoutSystem {

    public static void main(String[] args) {

        System.out.println("=== Flexible Checkout System ===");


        // ---------- 測試 1 ----------
        System.out.println("\n--- 測試 1：原價 + Email ---");

        CheckoutService service1 =
                new CheckoutService(
                        new RegularPricing(),
                        new EmailNotification()
                );

        CheckoutResult result1 =
                service1.checkout(
                        "ORD001",
                        1000,
                        "amy@example.com"
                );

        result1.printResult();


        // ---------- 測試 2 ----------
        System.out.println("\n--- 測試 2：VIP + Email ---");

        CheckoutService service2 =
                new CheckoutService(
                        new VipPricing(),
                        new EmailNotification()
                );

        CheckoutResult result2 =
                service2.checkout(
                        "ORD002",
                        2000,
                        "tom@example.com"
                );

        result2.printResult();


        // ---------- 測試 3 ----------
        System.out.println("\n--- 測試 3：滿額折扣 + SMS ---");

        CheckoutService service3 =
                new CheckoutService(
                        new FullReductionPricing(),
                        new SmsNotification()
                );

        CheckoutResult result3 =
                service3.checkout(
                        "ORD003",
                        2500,
                        "0912345678"
                );

        result3.printResult();


        // ---------- 測試 4 ----------
        System.out.println("\n--- 測試 4：原價 + Console ---");

        CheckoutService service4 =
                new CheckoutService(
                        new RegularPricing(),
                        new ConsoleNotification()
                );

        CheckoutResult result4 =
                service4.checkout(
                        "ORD004",
                        1500,
                        "System"
                );

        result4.printResult();


        // ---------- 測試 5 ----------
        System.out.println("\n--- 測試 5：VIP + SMS ---");

        CheckoutService service5 =
                new CheckoutService(
                        new VipPricing(),
                        new SmsNotification()
                );

        CheckoutResult result5 =
                service5.checkout(
                        "ORD005",
                        3000,
                        "0987654321"
                );

        result5.printResult();


        // ---------- 測試 6 ----------
        System.out.println("\n--- 測試 6：滿額折扣 + Console ---");

        CheckoutService service6 =
                new CheckoutService(
                        new FullReductionPricing(),
                        new ConsoleNotification()
                );

        CheckoutResult result6 =
                service6.checkout(
                        "ORD006",
                        1800,
                        "Admin"
                );

        result6.printResult();
    }
}