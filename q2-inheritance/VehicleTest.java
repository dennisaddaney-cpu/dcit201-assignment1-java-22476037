
public class VehicleTest {

    public static void main(String[] args) {

        // Create one object of each vehicle type
        Vehicle[] vehicles = {

            new Trotro(
                "GR-1234-24", 15, 5.00, "Legon to Madina"
            ),

            new Taxi(
                "GR-5678-24", 10.00, true
            ),

            new IntercityBus(
                "GR-9012-24", 45, 20.00, "STC"
            ),

            new VipBus(
                "GR-3456-24", 30, 30.00, "VIP Jeoun", true
            )
        };

        // Distance of the journey
        double distance = 20;

        System.out.println("======================================");
        System.out.println("       TRANSPORT FARE SYSTEM");
        System.out.println("======================================");

        // Loop through the vehicles
        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            System.out.printf(
                "Fare for %.2f km: GHS %.2f%n",
                distance,
                vehicle.calculateFare(distance)
            );
        }

        System.out.println("\n======================================");
        System.out.println("          END OF TEST");
        System.out.println("======================================");
    }
}
