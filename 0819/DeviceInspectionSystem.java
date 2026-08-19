abstract class Device {

    protected String name;

    public Device(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // 每種設備都必須實作自己的診斷方式
    public abstract void runDiagnostic();
}


class Laptop extends Device {

    public Laptop(String name) {
        super(name);
    }

    @Override
    public void runDiagnostic() {
        System.out.println(
                "Laptop " + name + "：檢查電池、記憶體與硬碟"
        );
    }
}


class Printer extends Device {

    public Printer(String name) {
        super(name);
    }

    @Override
    public void runDiagnostic() {
        System.out.println(
                "Printer " + name + "：檢查墨水與紙張狀態"
        );
    }

    // Printer 特有的方法
    public void cleanPrintHead() {
        System.out.println(
                "Printer " + name + "：正在清潔列印頭"
        );
    }
}


class Router extends Device {

    public Router(String name) {
        super(name);
    }

    @Override
    public void runDiagnostic() {
        System.out.println(
                "Router " + name + "：檢查網路與連線狀態"
        );
    }
}


public class DeviceInspectionSystem {

    public static void main(String[] args) {

        // 使用 Device[] 保存不同 subclass 物件
        Device[] devices = {
            new Laptop("ASUS Laptop"),
            new Printer("HP Printer"),
            new Router("TP-Link Router"),
            new Printer("Canon Printer")
        };

        System.out.println("=== 設備檢查系統 ===");

        for (Device device : devices) {

            System.out.println("\n設備：" + device.getName());

            // Polymorphism
            device.runDiagnostic();

            // 只有 Printer 才需要清潔列印頭
            if (device instanceof Printer printer) {
                printer.cleanPrintHead();
            }
        }
    }
}