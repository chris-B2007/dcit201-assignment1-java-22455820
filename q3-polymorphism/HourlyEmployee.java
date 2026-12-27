//Name: Bondam Christopher Kweku | ID: 22455820 | Question 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularPay = 160 * hourlyRate;
        double overtimePay = 0;

        if (hoursWorked > 160) {
            overtimePay = (hoursWorked - 160) * hourlyRate * 1.5;
        }

        return regularPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
