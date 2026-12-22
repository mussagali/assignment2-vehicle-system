import java.util.Objects;

public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private Driver driver;

    protected Vehicle(String brand, int year) {
        this.brand = Objects.requireNonNull(brand, "brand");
        this.year = year;
    }

    // Assignment is managed by the fleet in this package.
    void assignDriver(Driver driver) {
        this.driver = Objects.requireNonNull(driver, "driver");
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: unassigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }
}
