
public class VipBus extends IntercityBus {

    // Private Wi-Fi field
    private boolean hasWifi;

    // Constructor
    public VipBus(String registrationNumber, int capacity,
                  double baseFare, String company,
                  boolean hasWifi) {

        super(registrationNumber, capacity, baseFare, company);

        this.hasWifi = hasWifi;
    }

    // Override fare calculation
    @Override
    public double calculateFare(double km) {

        return 1.5 * super.calculateFare(km);
    }

    // Override vehicle details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Wi-Fi: "
                + (hasWifi ? "Available" : "Not Available");
    }
}
