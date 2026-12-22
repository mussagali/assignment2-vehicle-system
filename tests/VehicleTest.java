import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleTest {
    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream stream = new PrintStream(buffer)) {
            System.setOut(stream);
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString().replace("\r\n", "\n");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void testVehicle(Vehicle vehicle, String start, String info, String stop) {
        check(capture(vehicle::startEngine).trim().equals(start), start);
        check(capture(vehicle::displayInfo).trim().equals(info), info);
        check(capture(vehicle::stopEngine).trim().equals(stop), stop);
    }

    public static void main(String[] args) {
        Car car = new Car("A", 2010, 2, "petrol");
        Motorcycle bike = new Motorcycle("B", 2011, false);
        testVehicle(car, "A engine starts with the ignition key.",
                "Vehicle: A (2010)\nCar: 2 doors, petrol", "A engine shuts off.");
        testVehicle(bike, "B starts with a push of the starter button.",
                "Vehicle: B (2011)\nMotorcycle: no sidecar", "B stops with the kill switch.");
        testVehicle(new Truck("C", 2012, 7.5, 2), "C diesel engine rumbles to life.",
                "Vehicle: C (2012)\nTruck: 7.5 t payload, 2 axles", "C diesel engine winds down.");
        testVehicle(new ElectricCar("D", 2013, 4, 55), "D electric motor is ready.",
                "Vehicle: D (2013)\nCar: 4 doors, electric\nBattery: 55 kWh",
                "D electric motor powers down.");

        check(capture(car::displayDriverInfo).trim().equals("Driver: unassigned"), "New car");
        Driver driver = new Driver("Test", "123");
        car.assignDriver(driver);
        bike.assignDriver(driver);
        try {
            car.assignDriver(null);
            throw new AssertionError("Accepted a null driver");
        } catch (NullPointerException expected) {
            check("driver".equals(expected.getMessage()), "Null driver diagnostic");
        }
        for (Vehicle v : new Vehicle[]{car, bike}) {
            check(capture(v::displayDriverInfo).trim().equals("Driver: Test (license 123)"),
                    "Shared driver");
        }

        String[] blocks = capture(() -> Main.main(new String[0])).trim().split("\n\n");
        String[] brands = {"Toyota", "Ural", "Volvo", "Nissan"};
        String[] names = {"Dana", "Arman", "Arman", "Dana"};
        check(blocks.length == brands.length, "Fleet size");
        for (int i = 0; i < blocks.length; i++) {
            String[] lines = blocks[i].split("\n");
            check(lines[0].startsWith(brands[i]) && lines[1].startsWith("Vehicle: " + brands[i])
                    && lines[lines.length - 2].startsWith("Driver: " + names[i])
                    && lines[lines.length - 1].startsWith(brands[i]), blocks[i]);
        }
        System.out.println("All vehicle tests passed.");
    }
}
