//Name: Bondam Christopher Kweku | ID: 22455820 | Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static void describe(Employee e) {
        if (e instanceof HourlyEmployee he) {
            System.out.println(e.getName() + " worked " + he.getHoursWorked() + " hours");
        } else if (e instanceof CommissionEmployee ce) {
            System.out.println(e.getName() + " sold GHS " + ce.getSalesTotal());
        } else {
            System.out.println(e.getName() + " is on a fixed amount");
        }
    }
}
