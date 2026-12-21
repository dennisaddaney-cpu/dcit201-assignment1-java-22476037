
public class Trotro extends Vehicle {

    // Private route field
    private String route;

    // Constructor
    public Trotro(String registrationNumber, int capacity,
                  double baseFare, String route) {

        super(registrationNumber, capacity, baseFare);

        this.route = route;
    }

    // Override fare calculation
    @Override
    public double calculateFare(double km) {

        return baseFare + 0.80 * km;
    }

    // Override vehicle details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Route: " + route;
    }
}
