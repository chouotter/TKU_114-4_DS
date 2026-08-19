abstract class Transport {
    protected String routeName;

    public Transport(String routeName) {
        this.routeName = routeName;
    }

    public String getRouteName() {
        return routeName;
    }

    // 抽象方法，由子類別自己決定如何計算票價
    public abstract int calculateFare(int distance);
}


class Bus extends Transport {

    public Bus(String routeName) {
        super(routeName);
    }

    @Override
    public int calculateFare(int distance) {
        // 公車：基本票價 15 元，每公里加 2 元
        return 15 + distance * 2;
    }
}


class Taxi extends Transport {

    public Taxi(String routeName) {
        super(routeName);
    }

    @Override
    public int calculateFare(int distance) {
        // 計程車：基本票價 85 元，每公里加 25 元
        return 85 + distance * 25;
    }
}


public class TransportFareSystem {

    public static void main(String[] args) {

        int distance = 10;

        // 使用 Transport[] 保存不同 subclass 物件
        Transport[] transports = {
            new Bus("台北車站 - 淡水"),
            new Taxi("台北車站 - 信義區"),
            new Bus("板橋 - 西門"),
            new Taxi("板橋 - 台北車站")
        };

        System.out.println("=== 交通票價系統 ===");
        System.out.println("搭乘距離：" + distance + " 公里");
        System.out.println();

        for (Transport transport : transports) {
            System.out.println("路線：" + transport.getRouteName());
            System.out.println("票價：" + transport.calculateFare(distance) + " 元");
            System.out.println("--------------------");
        }
    }
}