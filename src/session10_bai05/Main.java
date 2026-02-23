package session10_bai05;

public class Main {
    public static void main(String[] args) {

        Employee[] employees = {
                new OfficeStaff("An", 8000000),
                new Manager("Binh", 15000000, 5000000)
        };

        System.out.println("===== BẢNG LƯƠNG =====");

        for (Employee e : employees) {
            System.out.println("Tên: " + e.getName());
            System.out.println("Lương cơ bản: " + e.baseSalary);

            if (e instanceof BonusCalculator) {
                BonusCalculator b = (BonusCalculator) e;
                System.out.println("Thưởng KPI: " + b.getBonus());
            } else {
                System.out.println("Thưởng KPI: Không có");
            }

            System.out.println("=> Tổng lương: " + e.calculateSalary());
            System.out.println("----------------------");
        }
    }
}
