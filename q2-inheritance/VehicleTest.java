// Name: Antwi Silas
// Student ID: 22450666
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        IntercityBus bus = new IntercityBus("GT-9012-22", 45, 50.0, "STC");

        // One of each vehicle type
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.0, "Adum - Tech"),
                new Taxi("AS-5678-23", 10.0, true),
                bus,
                new VipBus("AS-3456-25", 30, 60.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
            System.out.println();
        }

        // Taxi without A/C has no 20% increase (expect 40.00)
        Taxi plainTaxi = new Taxi("AS-1111-24", 10.0, false);
        System.out.println(plainTaxi.getDetails());
        System.out.printf("Fare for 20 km: GHS %.2f%n", plainTaxi.calculateFare(20));

        // Getters
        System.out.println("Registration: " + bus.getRegistrationNumber());
        System.out.println("Capacity: " + bus.getCapacity());
        System.out.println("Company: " + bus.getCompany());
    }
}
