public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " starts with a push of the starter button.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Motorcycle: " + (hasSidecar ? "with sidecar" : "no sidecar"));
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " stops with the kill switch.");
    }
}
