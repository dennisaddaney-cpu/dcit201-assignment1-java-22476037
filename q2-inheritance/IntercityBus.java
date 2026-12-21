
public class IntercityBus extends Vehicle {

    // Private company field
    private String company;

    // Constructor
    public IntercityBus(String registrationNumber, int capacity,
                        double baseFare, String company) {

        super(registrationNumber, capacity, baseFare);

        this.company = company;
    }

    // Getter for company
    public String getCompany() {
        return company;
    }

    // Override vehicle details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Company: " + company;
    }
}
