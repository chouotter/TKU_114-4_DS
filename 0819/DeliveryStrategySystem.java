interface DeliveryMethod {

    int calculateFee();

    String getEstimate();
}


// 宅配
class HomeDelivery implements DeliveryMethod {

    @Override
    public int calculateFee() {
        return 100;
    }

    @Override
    public String getEstimate() {
        return "宅配預計 1～2 個工作天送達";
    }
}


// 超商取貨
class StorePickup implements DeliveryMethod {

    @Override
    public int calculateFee() {
        return 60;
    }

    @Override
    public String getEstimate() {
        return "超商取貨預計 2～3 個工作天到店";
    }
}


// 自取
class SelfPickup implements DeliveryMethod {

    @Override
    public int calculateFee() {
        return 0;
    }

    @Override
    public String getEstimate() {
        return "可於營業時間內自行取貨";
    }
}


// 訂單服務
class OrderService {

    // Composition：OrderService 保存 DeliveryMethod
    private DeliveryMethod deliveryMethod;

    public OrderService(DeliveryMethod deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public int calculateDeliveryFee() {
        return deliveryMethod.calculateFee();
    }

    public String getDeliveryEstimate() {
        return deliveryMethod.getEstimate();
    }

    public void showDeliveryInfo() {
        System.out.println(
                "運費：" + calculateDeliveryFee() + " 元"
        );

        System.out.println(
                "預估說明：" + getDeliveryEstimate()
        );
    }
}


public class DeliveryStrategySystem {

    public static void main(String[] args) {

        DeliveryMethod homeDelivery =
                new HomeDelivery();

        DeliveryMethod storePickup =
                new StorePickup();

        DeliveryMethod selfPickup =
                new SelfPickup();


        System.out.println("=== 宅配 ===");

        OrderService order1 =
                new OrderService(homeDelivery);

        order1.showDeliveryInfo();


        System.out.println("\n=== 超商取貨 ===");

        OrderService order2 =
                new OrderService(storePickup);

        order2.showDeliveryInfo();


        System.out.println("\n=== 自取 ===");

        OrderService order3 =
                new OrderService(selfPickup);

        order3.showDeliveryInfo();
    }
}