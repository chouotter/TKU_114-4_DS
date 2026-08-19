interface ReportExporter {

    void export(String title, int[] values);
}


// CSV 格式
class CsvExporter implements ReportExporter {

    @Override
    public void export(String title, int[] values) {

        System.out.println("=== CSV Export ===");

        System.out.println("title," + title);

        System.out.print("values");

        if (values != null) {
            for (int value : values) {
                System.out.print("," + value);
            }
        }

        System.out.println();
    }
}


// JSON 格式
class JsonExporter implements ReportExporter {

    @Override
    public void export(String title, int[] values) {

        System.out.println("=== JSON Export ===");

        System.out.println("{");
        System.out.println("  \"title\": \"" + title + "\",");
        System.out.print("  \"values\": [");

        if (values != null) {

            for (int i = 0; i < values.length; i++) {

                System.out.print(values[i]);

                if (i < values.length - 1) {
                    System.out.print(", ");
                }
            }
        }

        System.out.println("]");
        System.out.println("}");
    }
}


// 純文字格式
class TextExporter implements ReportExporter {

    @Override
    public void export(String title, int[] values) {

        System.out.println("=== Text Export ===");

        System.out.println("報表名稱：" + title);

        System.out.print("資料：");

        if (values == null || values.length == 0) {
            System.out.println("無資料");
            return;
        }

        for (int value : values) {
            System.out.print(value + " ");
        }

        System.out.println();
    }
}


public class ReportExporterFactory {

    // Factory Method
    public static ReportExporter createExporter(String format) {

        if (format == null) {
            return new TextExporter();
        }

        switch (format.trim().toLowerCase()) {

            case "csv":
                return new CsvExporter();

            case "json":
                return new JsonExporter();

            case "text":
            case "txt":
                return new TextExporter();

            default:
                // 不支援的格式使用 TextExporter
                return new TextExporter();
        }
    }


    // 只依賴 ReportExporter interface
    public static void exportReport(
            ReportExporter exporter,
            String title,
            int[] values) {

        if (exporter == null) {
            System.out.println("錯誤：Exporter 不可為 null");
            return;
        }

        if (title == null || title.trim().isEmpty()) {
            title = "Untitled Report";
        }

        exporter.export(title, values);
    }


    public static void main(String[] args) {

        int[] sales = {100, 200, 150, 300, 250};

        System.out.println("=== CSV 報表 ===");

        ReportExporter csv =
                createExporter("csv");

        exportReport(
                csv,
                "Monthly Sales",
                sales
        );


        System.out.println("\n=== JSON 報表 ===");

        ReportExporter json =
                createExporter("json");

        exportReport(
                json,
                "Monthly Sales",
                sales
        );


        System.out.println("\n=== Text 報表 ===");

        ReportExporter text =
                createExporter("text");

        exportReport(
                text,
                "Monthly Sales",
                sales
        );


        System.out.println("\n=== 不支援格式 ===");

        ReportExporter unknown =
                createExporter("pdf");

        exportReport(
                unknown,
                "Unknown Format Report",
                sales
        );


        System.out.println("\n=== null values 測試 ===");

        ReportExporter nullTest =
                createExporter("json");

        exportReport(
                nullTest,
                "Empty Report",
                null
        );
    }
}