//Name: Bondam Christopher Kweku | ID: 22455820 | Question 2

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        String wifi = hasWifi ? "Yes" : "No";
        return super.getDetails() + " | Wi-Fi: " + wifi;
    }
}
