# Vehicle Management System

Java OOP · Assignment 2

This console application runs four vehicles through the same sequence. Each vehicle starts, prints its specifications and assigned driver, then stops. The fleet includes two cars with different power sources, a motorcycle with a sidecar and a three-axle truck.

## Compile and run

From the repository root with JDK 17, run the following commands. The compiled classes also work on Java 8.

```sh
javac --release 8 -d out src/*.java
java -cp out Main
```

No external libraries are required. With JDK 8 itself, omit `--release 8`.

## Class hierarchy

![UML class diagram showing Vehicle, its subclasses and the shared Driver association](docs/uml-diagram.png)

`Vehicle` is abstract. Its constructor initializes the brand and year. Its concrete `displayInfo()` prints both values, while `startEngine()` and `stopEngine()` require implementations from subclasses. Each direct subclass calls `super(brand, year)` and extends the output of `super.displayInfo()`.

| Class | Inherits from | Added information | Engine overrides |
| --- | --- | --- | --- |
| Car | Vehicle | Door count and fuel type | Turn the ignition key and shut off the engine |
| Motorcycle | Vehicle | Sidecar presence | Use the starter button and kill switch |
| Truck | Vehicle | Payload in tonnes and axle count | Start and wind down a diesel engine |
| ElectricCar | Car | Battery capacity in kWh | Enable and power down the electric motor |

`ElectricCar` inherits from `Vehicle` indirectly. Its constructor passes the door count and electric fuel type to `Car`, which passes the brand and year to `Vehicle`. The loop in `Main` uses only the `Vehicle[]` array and the public methods of `Vehicle`. Java selects the overriding methods at runtime.

### Composition and aggregation

Each vehicle stores a private `Driver` reference and delegates printing the name and license number to that object. This is object composition in the broad sense of a “has-a” relationship. In UML the relationship is shared aggregation because drivers exist independently of vehicles. Dana drives both cars, and Arman drives the motorcycle and truck. Each pair uses the same driver instance.

A new vehicle prints `Driver: unassigned` until a driver is assigned. Passing null to `assignDriver` raises a `NullPointerException` before the current assignment changes. All four vehicles in the demo have drivers.

### Access modifiers

- `public` exposes the methods used by the fleet loop.
- `protected` lets subclasses call the base constructor and read the final `brand` field in engine messages.
- `private` keeps the year, driver reference, driver details and vehicle-specific fields inside their declaring classes.
- Default access (no modifier) limits `assignDriver` to the same package as `Main` and `Vehicle`.

## Program output

![Run of Main showing the four vehicles, their engine messages, specifications and drivers](docs/screenshots/fleet.png)

## Tests

Run from the repository root with JDK 17.

```sh
javac --release 8 -d out src/*.java tests/VehicleTest.java
java -cp out VehicleTest
```

The tests check each type's start and stop messages, inherited and type-specific fields, an unassigned vehicle, shared drivers and null rejection. They also run `Main` and verify the order and driver assignments of all four output blocks. A successful run prints `All vehicle tests passed.`

## Reflection

Inheritance kept the brand, year and driver logic in one place. Adding an electric car made the benefit of overriding clear. It could reuse the door count and fuel description from Car, add the battery capacity and replace both engine messages. The loop stayed the same.

The trickiest access decision was choosing between protected and default access. Both allow access from the same package, so the difference is easy to miss in this project. A subclass in another package could still read its inherited protected brand, but it could not call the package-private assignment method. Keeping the year private also worked well because only the base display method needs it.
