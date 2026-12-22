import java.util.Objects;

public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = Objects.requireNonNull(fuelType, "fuelType");
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " engine starts with the ignition key.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Car: " + doors + " doors, " + fuelType);
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " engine shuts off.");
    }
}
