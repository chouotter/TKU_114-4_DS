class Book {

    private String id;
    private String title;
    private int price;
    private int stock;

    // Constructor
    public Book(String id, String title, int price, int stock) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return "書號：" + id
                + "，書名：" + title
                + "，價格：" + price
                + "，庫存：" + stock;
    }
}


public class BookArrayReport {

    public static void main(String[] args) {

        // 建立 Book 物件陣列
        Book[] books = {
                new Book("B001", "Java 程式設計", 650, 5),
                new Book("B002", "資料結構", 720, 2),
                new Book("B003", "演算法入門", 850, 3),
                new Book("B004", "資料庫系統", 600, 8)
        };

        // 1. 輸出所有書籍
        System.out.println("=== 所有書籍 ===");

        for (Book book : books) {
            System.out.println(book);
        }


        // 2. 計算庫存總價值
        int totalValue = 0;

        for (Book book : books) {
            totalValue += book.getPrice() * book.getStock();
        }

        System.out.println("\n=== 庫存總價值 ===");
        System.out.println("總價值：" + totalValue);


        // 3. 找出價格最高的書
        Book mostExpensive = books[0];

        for (Book book : books) {
            if (book.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = book;
            }
        }

        System.out.println("\n=== 價格最高的書 ===");
        System.out.println(mostExpensive);


        // 4. 輸出庫存小於或等於 3 的書
        System.out.println("\n=== 低庫存書籍 ===");

        for (Book book : books) {
            if (book.getStock() <= 3) {
                System.out.println(book);
            }
        }
    }
}