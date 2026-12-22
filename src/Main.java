public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2021, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2019, true);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Nissan", 2023, 5, 62);

        Driver dana = new Driver("Dana", "DEMO-101");
        Driver arman = new Driver("Arman", "DEMO-202");
        car.assignDriver(dana);
        motorcycle.assignDriver(arman);
        truck.assignDriver(arman);
        electricCar.assignDriver(dana);

        // Each call dispatches to the actual type stored in the array.
        Vehicle[] fleet = {car, motorcycle, truck, electricCar};
        for (Vehicle vehicle : fleet) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
