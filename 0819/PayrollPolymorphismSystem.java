abstract class Employee {

    protected String id;
    protected String name;

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // 由 subclass 實作自己的薪資計算方式
    public abstract double calculatePay();
}


// 月薪員工
class SalariedEmployee extends Employee {

    private double monthlySalary;

    public SalariedEmployee(
            String id,
            String name,
            double monthlySalary) {

        super(id, name);

        if (monthlySalary < 0) {
            this.monthlySalary = 0;
        } else {
            this.monthlySalary = monthlySalary;
        }
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }
}


// 時薪員工
class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(
            String id,
            String name,
            double hourlyRate,
            double hoursWorked) {

        super(id, name);

        if (hourlyRate < 0) {
            this.hourlyRate = 0;
        } else {
            this.hourlyRate = hourlyRate;
        }

        if (hoursWorked < 0) {
            this.hoursWorked = 0;
        } else {
            this.hoursWorked = hoursWorked;
        }
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}


// 業務員工
class SalesEmployee extends Employee {

    private double baseSalary;
    private double salesAmount;
    private double commissionRate;

    public SalesEmployee(
            String id,
            String name,
            double baseSalary,
            double salesAmount,
            double commissionRate) {

        super(id, name);

        this.baseSalary = Math.max(0, baseSalary);
        this.salesAmount = Math.max(0, salesAmount);
        this.commissionRate = Math.max(0, commissionRate);
    }

    @Override
    public double calculatePay() {
        return baseSalary + salesAmount * commissionRate;
    }
}


public class PayrollPolymorphismSystem {

    public static void main(String[] args) {

        // 使用 Employee[] 保存不同 subclass
        Employee[] employees = {
            new SalariedEmployee(
                    "E001", "Amy", 45000),

            new HourlyEmployee(
                    "E002", "Tom", 200, 160),

            new SalesEmployee(
                    "E003", "John", 30000, 200000, 0.1),

            new SalariedEmployee(
                    "E004", "Mary", 50000),

            new HourlyEmployee(
                    "E005", "David", 250, 120)
        };

        double totalPay = 0;
        Employee highestEmployee = null;
        double highestPay = 0;

        System.out.println("=== 員工薪資與獎金系統 ===");

        for (Employee employee : employees) {

            // Polymorphism
            double pay = employee.calculatePay();

            System.out.println(
                    employee.getId()
                            + " "
                            + employee.getName()
                            + " 薪資："
                            + pay
            );

            // 計算薪資總額
            totalPay += pay;

            // 找最高薪資
            if (highestEmployee == null || pay > highestPay) {
                highestPay = pay;
                highestEmployee = employee;
            }
        }

        System.out.println();
        System.out.println("=== 薪資統計 ===");

        System.out.println("薪資總額：" + totalPay);

        if (highestEmployee != null) {
            System.out.println(
                    "最高薪資員工："
                            + highestEmployee.getName()
            );

            System.out.println(
                    "最高薪資：" + highestPay
            );
        }
    }
}