//Name: Bondam Christopher Kweku | ID: 22455820 | Question 2

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare *= 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String ac = airConditioned ? "Yes" : "No";
        return super.getDetails() + " | Air-Conditioned: " + ac;
    }
}
