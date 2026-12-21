public class Taxi extends Vehicle {

    private boolean airConditioned;

    // Constructor
    public Taxi(String registrationNumber, double baseFare,
                boolean airConditioned) {

        // A taxi always has a capacity of 4
        super(registrationNumber, 4, baseFare);

        this.airConditioned = airConditioned;
    }

    // Calculate taxi fare
    @Override
    public double calculateFare(double km) {

        // Calculate the normal fare using the Vehicle class
        double fare = super.calculateFare(km);

        // Add 20% if the taxi has air conditioning
        if (airConditioned) {
            fare += fare * 0.20;
        }

        return fare;
    }

    // Display taxi details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Air Conditioned: "
                + (airConditioned ? "Yes" : "No");
    }
}