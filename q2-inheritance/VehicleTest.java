//Name: Bondam Christopher Kweku | ID: 22455820 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("===== TESTING VEHICLES =====\n");

        // Create one of each vehicle type. this is for test purposes
        Vehicle[] vehicles = new Vehicle[4];

        vehicles[0] = new Trotro("GR-0001-24", 15, 2.50, "Makola-Tema");
        vehicles[1] = new Taxi("GR-0002-24", 5.00, true);
        vehicles[2] = new IntercityBus("GR-0003-24", 50, 3.00, "OSA Transport");
        vehicles[3] = new VipBus("GR-0004-24", 30, 4.00, "Gold Coast Express", true);

        // For each vehicle, print details and fare for 20 km
        double km = 20;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for " + km + " km: GHS " + String.format("%.2f", v.calculateFare(km)));
            System.out.println();
        }

        System.out.println("===== TESTING POLYMORPHISM =====");
        System.out.println("All vehicles use the same Vehicle[] array");
        System.out.println("Each one calculates its own fare correctly");
    }
}
