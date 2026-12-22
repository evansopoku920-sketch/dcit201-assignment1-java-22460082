public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 10.0, "Legon to Madina"),

            new Taxi("GW-4567-25", 20.0, true),

            new IntercityBus("GT-7890-26", 50, 30.0, "VIP Jeoun"),

            new VipBus("GH-2222-27", 40, 50.0, "STC", true)
        };

        // Display vehicle details and fares
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}