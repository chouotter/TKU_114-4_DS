import java.util.ArrayList;

// Generic Repository
class Repository<T> {

    private ArrayList<T> data;

    public Repository() {
        data = new ArrayList<>();
    }

    // 新增資料
    public void add(T item) {
        data.add(item);
    }

    // 依 index 取得資料
    public T get(int index) {
        if (index < 0 || index >= data.size()) {
            return null;
        }

        return data.get(index);
    }

    // 依 index 刪除資料
    public T remove(int index) {
        if (index < 0 || index >= data.size()) {
            return null;
        }

        return data.remove(index);
    }

    // 取得資料數量
    public int size() {
        return data.size();
    }

    // 完整輸出
    public void printAll() {
        if (data.isEmpty()) {
            System.out.println("(Repository 為空)");
            return;
        }

        for (int i = 0; i < data.size(); i++) {
            System.out.println(i + ": " + data.get(i));
        }
    }
}


// 商品類別
class Product {

    private int id;
    private String name;
    private int price;

    public Product(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}


// 主程式
public class GenericRepositorySystem {

    public static void main(String[] args) {

        // =========================
        // Repository<String>
        // =========================
        Repository<String> stringRepository = new Repository<>();

        stringRepository.add("Java");
        stringRepository.add("Python");
        stringRepository.add("C++");

        System.out.println("=== Repository<String> ===");
        stringRepository.printAll();

        System.out.println("\n資料數量：" +
                stringRepository.size());

        String first = stringRepository.get(0);

        System.out.println("index 0：" + first);

        String removed = stringRepository.remove(1);

        System.out.println("刪除：" + removed);

        System.out.println("\n刪除後：");
        stringRepository.printAll();


        // =========================
        // Repository<Product>
        // =========================
        Repository<Product> productRepository = new Repository<>();

        productRepository.add(
                new Product(101, "Keyboard", 890));

        productRepository.add(
                new Product(102, "Mouse", 490));

        productRepository.add(
                new Product(103, "Monitor", 5200));

        System.out.println("\n=== Repository<Product> ===");
        productRepository.printAll();

        System.out.println("\n商品數量：" +
                productRepository.size());

        Product product = productRepository.get(1);

        System.out.println("index 1 商品：" + product);

        Product removedProduct =
                productRepository.remove(0);

        System.out.println("刪除商品：" +
                removedProduct);

        System.out.println("\n刪除後：");
        productRepository.printAll();


        // =========================
        // 不合法 index 測試
        // =========================
        System.out.println("\n=== 不合法 index 測試 ===");

        System.out.println(
                "get(100)：" +
                productRepository.get(100));

        System.out.println(
                "remove(-1)：" +
                productRepository.remove(-1));
    }
}