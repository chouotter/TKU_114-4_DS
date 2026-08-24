class Result<T> {
    private boolean success;
    private String message;
    private T data;

    public Result(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public void display() {
        System.out.println("success: " + success);
        System.out.println("message: " + message);

        if (data != null) {
            System.out.println("data: " + data);
        } else {
            System.out.println("data: null");
        }
    }
}

public class GenericResultDemo {

    public static void main(String[] args) {

        // Result<String>
        Result<String> stringResult =
                new Result<>(true, "取得姓名成功", "Sean");

        // Result<Integer>
        Result<Integer> integerResult =
                new Result<>(true, "取得分數成功", 95);

        // 失敗的 Result，data 為 null
        Result<String> failedResult =
                new Result<>(false, "找不到資料", null);

        System.out.println("=== String Result ===");
        stringResult.display();

        System.out.println("\n=== Integer Result ===");
        integerResult.display();

        System.out.println("\n=== Failed Result ===");
        failedResult.display();

        // 不需要 cast
        String name = stringResult.getData();
        Integer score = integerResult.getData();

        System.out.println("\n=== 取出資料 ===");
        System.out.println("姓名: " + name);
        System.out.println("分數: " + score);

        // 以下如果取消註解，會直接編譯錯誤
        // Integer wrong = stringResult.getData();
    }
}