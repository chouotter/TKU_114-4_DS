interface Exportable {
    void export();
}


interface Compressible {
    void compress();
}


class BackupDocument implements Exportable, Compressible {

    private String fileName;

    public BackupDocument(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void export() {
        System.out.println("正在匯出文件：" + fileName);
    }

    @Override
    public void compress() {
        System.out.println("正在壓縮文件：" + fileName);
    }

    public void showInfo() {
        System.out.println("文件名稱：" + fileName);
    }
}


public class DocumentCapabilityDemo {

    public static void main(String[] args) {

        // 建立一個 BackupDocument 物件
        BackupDocument document =
                new BackupDocument("backup.txt");

        // 使用不同 interface reference 指向同一個物件
        Exportable exportRef = document;
        Compressible compressRef = document;

        System.out.println("=== 文件功能展示 ===");

        exportRef.export();
        compressRef.compress();

        System.out.println();

        // 驗證兩個 reference 指向同一個物件
        System.out.println(
                "是否指向同一物件：" +
                (exportRef == compressRef)
        );
    }
}