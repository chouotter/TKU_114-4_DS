abstract class EmployeeBase {

    protected String id;
    protected String name;

    public EmployeeBase(String id, String name) {
        this.id = id;
        this.name = name;

        System.out.println("EmployeeBase constructor");
    }

    public abstract double calculatePay();

    public void showInfo() {
        System.out.println("員工編號：" + id);
        System.out.println("員工姓名：" + name);
        System.out.println("薪資：" + calculatePay());
    }
}


class FullTimeEmployee extends EmployeeBase {

    private double salary;

    public FullTimeEmployee(String id, String name, double salary) {

        // 呼叫父類別 constructor
        super(id, name);

        // 負數薪資轉成 0
        if (salary < 0) {
            this.salary = 0;
        } else {
            this.salary = salary;
        }

        System.out.println("FullTimeEmployee constructor");
    }

    @Override
    public double calculatePay() {
        return salary;
    }
}


class PartTimeEmployee extends EmployeeBase {

    private double hourlyRate;
    private double hours;

    public PartTimeEmployee(
            String id,
            String name,
            double hourlyRate,
            double hours) {

        // 呼叫父類別 constructor
        super(id, name);

        // 負數時薪轉成 0
        if (hourlyRate < 0) {
            this.hourlyRate = 0;
        } else {
            this.hourlyRate = hourlyRate;
        }

        // 負數時數轉成 0
        if (hours < 0) {
            this.hours = 0;
        } else {
            this.hours = hours;
        }

        System.out.println("PartTimeEmployee constructor");
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hours;
    }
}


public class EmployeeConstructorChain {

    public static void main(String[] args) {

        System.out.println("=== 建立正職員工 ===");

        FullTimeEmployee fullTime =
                new FullTimeEmployee(
                        "F001",
                        "Amy",
                        45000
                );

        fullTime.showInfo();


        System.out.println("\n=== 建立兼職員工 ===");

        PartTimeEmployee partTime =
                new PartTimeEmployee(
                        "P001",
                        "Tom",
                        200,
                        80
                );

        partTime.showInfo();


        System.out.println("\n=== 測試負數資料 ===");

        FullTimeEmployee invalidFullTime =
                new FullTimeEmployee(
                        "F002",
                        "John",
                        -30000
                );

        invalidFullTime.showInfo();

        PartTimeEmployee invalidPartTime =
                new PartTimeEmployee(
                        "P002",
                        "Mary",
                        -200,
                        -50
                );

        invalidPartTime.showInfo();
    }
}