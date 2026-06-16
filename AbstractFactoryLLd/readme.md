# Abstract Factory Design Pattern

## Intent

Provide an interface for creating families of related or dependent objects without specifying their concrete classes.

---

## Example

This implementation models two parking system variants:

* Smart Parking
* Standard Parking

Each parking factory creates objects that belong to the same family.

### Smart Family

* SmartCar
* SmartBus
* SmartTicket

### Standard Family

* StandardCar
* StandardBus
* StandardTicket

---

## Structure

```
                    ParkingFactory
                   /              \
      SmartParkingFactory    StandardParkingFactory
               |                      |
               |                      |
        VehicleFactory         VehicleFactory
           /      \              /      \
     createCar() createBus() createCar() createBus()
          |           |            |           |
     SmartCar    SmartBus    StandardCar  StandardBus

                 createTicket()
                        |
          SmartTicket / StandardTicket
```

---

## Why Abstract Factory?

When multiple related objects should always be created together.

Example:

* Smart Parking → SmartCar + SmartTicket
* Standard Parking → StandardCar + StandardTicket

The client only chooses the factory and remains independent of concrete implementations.

---

## Advantages

* Encapsulates object creation.
* Ensures compatible object families.
* Follows the Open/Closed Principle for adding new families.
* Reduces coupling between client and concrete classes.

---

## Difference from Factory Method

| Factory Method           | Abstract Factory                         |
| ------------------------ | ---------------------------------------- |
| Creates one product      | Creates a family of related products     |
| Example: VehicleFactory  | Example: ParkingFactory                  |
| Focuses on one hierarchy | Coordinates multiple related hierarchies |

---

## Output

```
SmartCar
SmartBus
SmartTicket
```
