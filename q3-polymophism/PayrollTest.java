public class PayrollTest {

    public static void main(String[] args) {

        Employee employee1 = new Employee(
                "John Mensah", "ST001", 5000
        );

        Employee employee2 = new HourlyEmployee(
                "Akua Asante", "ST002", 25, 180
        );

        Employee employee3 = new CommissionEmployee(
                "Kwame Boateng", "ST003", 2000, 10000, 0.05
        );

        Employee employee4 = new Intern(
                "Ama Serwaa", "ST004"
        );

        Employee[] staff = {
                employee1,
                employee2,
                employee3,
                employee4
        };

        System.out.println("========== STAFF PAYROLL ==========");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("-----------------------------------");
        }

        System.out.println("\nTOTAL PAYROLL: GHS "
                + String.format("%.2f",
                Payroll.totalPayroll(staff)));

        System.out.println("\n========== BONUS CALCULATIONS ==========");

        System.out.println("10% Bonus for "
                + employee2.getName() + ": GHS "
                + String.format("%.2f",
                Payroll.calculateBonus(employee2)));

        System.out.println("15% Bonus for "
                + employee2.getName() + ": GHS "
                + String.format("%.2f",
                Payroll.calculateBonus(employee2, 15)));

        System.out.println("\n========== EMPLOYEE DESCRIPTIONS ==========");

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}