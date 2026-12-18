//Name: Bondam Christopher Kweku | ID: 22455820 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("===== TESTING POLYMORPHISM =====\n");

        Employee[] staff = new Employee[4];

        staff[0] = new Employee("Ama Mensah", "E001", 2000);
        staff[1] = new HourlyEmployee("Kofi Asante", "E002", 15.0, 180);
        staff[2] = new CommissionEmployee("Akosua Boateng", "E003", 1500, 5000, 0.05);
        staff[3] = new Intern("Benjamin Osei", "E004");

        System.out.println("===== ALL EMPLOYEES =====");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n===== TOTAL PAYROLL =====");
        double total = Payroll.totalPayroll(staff);
        System.out.println("Total: GHS " + String.format("%.2f", total));

        System.out.println("\n===== BONUSES =====");
        Employee first = staff[0];
        System.out.println(first.getName() + " 10% bonus: GHS " +
                String.format("%.2f", Payroll.calculateBonus(first)));
        System.out.println(first.getName() + " 15% bonus: GHS " +
                String.format("%.2f", Payroll.calculateBonus(first, 15)));

        System.out.println("\n===== DESCRIPTIONS =====");
        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}