import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class StoreProduct implements Comparable<StoreProduct> {

    private int id;
    private String name;
    private int price;
    private int stock;

    public StoreProduct(int id, String name, int price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Natural order：依 id 升冪
    @Override
    public int compareTo(StoreProduct other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return "StoreProduct{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                '}';
    }
}

public class ProductComparatorPractice {

    // Comparator 一：
    // price 升冪，同價時依 name 升冪
    static Comparator<StoreProduct> priceComparator =
            new Comparator<StoreProduct>() {
                @Override
                public int compare(StoreProduct p1, StoreProduct p2) {

                    int priceResult =
                            Integer.compare(p1.getPrice(), p2.getPrice());

                    if (priceResult != 0) {
                        return priceResult;
                    }

                    return p1.getName().compareTo(p2.getName());
                }
            };

    // Comparator 二：
    // stock 降冪，同庫存時依 id 升冪
    static Comparator<StoreProduct> stockComparator =
            new Comparator<StoreProduct>() {
                @Override
                public int compare(StoreProduct p1, StoreProduct p2) {

                    int stockResult =
                            Integer.compare(p2.getStock(), p1.getStock());

                    if (stockResult != 0) {
                        return stockResult;
                    }

                    return Integer.compare(p1.getId(), p2.getId());
                }
            };

    static void printProducts(List<StoreProduct> products) {
        for (StoreProduct product : products) {
            System.out.println(product);
        }
    }

    public static void main(String[] args) {

        List<StoreProduct> products = new ArrayList<>();

        // 至少五筆
        // Keyboard / Mouse 同價
        // Keyboard / Monitor 同庫存
        products.add(new StoreProduct(105, "Keyboard", 890, 10));
        products.add(new StoreProduct(102, "Mouse", 890, 20));
        products.add(new StoreProduct(108, "Monitor", 5200, 10));
        products.add(new StoreProduct(101, "USB Cable", 250, 30));
        products.add(new StoreProduct(103, "Headset", 1290, 20));

        System.out.println("=== 原始順序 ===");
        printProducts(products);


        // 1. Natural order
        // 一定先建立 copy
        List<StoreProduct> byId =
                new ArrayList<>(products);

        Collections.sort(byId);

        System.out.println("\n=== Natural Order：ID 升冪 ===");
        printProducts(byId);


        // 2. Price Comparator
        // 再建立新的 copy
        List<StoreProduct> byPrice =
                new ArrayList<>(products);

        byPrice.sort(priceComparator);

        System.out.println(
                "\n=== Price：價格升冪，同價依名稱 ===");
        printProducts(byPrice);


        // 3. Stock Comparator
        // 再建立新的 copy
        List<StoreProduct> byStock =
                new ArrayList<>(products);

        byStock.sort(stockComparator);

        System.out.println(
                "\n=== Stock：庫存降冪，同庫存依 ID ===");
        printProducts(byStock);


        // 確認原始資料沒有被排序
        System.out.println("\n=== 排序後的原始順序 ===");
        printProducts(products);
    }
}