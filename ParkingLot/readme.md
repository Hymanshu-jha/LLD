# Parking Lot System — Low Level Design (Java)

A simple object-oriented design for a multi-floor **Parking Lot Management System**, implemented in Java. The project demonstrates core OOP principles along with the **Factory** and **Strategy** design patterns to keep the system extensible and decoupled.

## Features

- Park and unpark vehicles (Cars, Bikes) across multiple floors and slots
- Pluggable slot allocation strategies (first-available, last-available)
- Vehicle creation abstracted via a factory + registry
- Ticket generation on successful parking
- Role-based people model (Admin, Attendant)

## Class Overview

| Component | Responsibility |
|---|---|
| `Person`, `Admin`, `Attendant` | Base entity for people interacting with the system |
| `Vehicle`, `Car`, `Bike` | Vehicle hierarchy with type and plate number |
| `VehicleFactory`, `CarFactory`, `BikeFactory`, `VehicleRegistry`, `VehicleService` | Factory pattern for creating vehicles based on type |
| `ParkingSlot` | Represents a single slot; handles park/unpark of a vehicle |
| `ParkingStrategy`, `FirstAvailableSlotStrategy`, `LastAvailableSlotStrategy` | Strategy pattern for selecting which slot to allocate |
| `ParkingFloor` | Manages a collection of slots on a floor using a chosen strategy |
| `ParkingLot` | Manages multiple floors and routes park/unpark requests |
| `ParkingManager` | High-level orchestration of parking/unparking workflows |
| `Ticket`, `TickeGenerator`, `ParkingResult` | Ticket creation and result objects returned after parking |

## Design Patterns Used

1. **Factory Pattern** – `VehicleFactory` implementations (`CarFactory`, `BikeFactory`) along with `VehicleRegistry` and `VehicleService` decouple vehicle object creation from client code.
2. **Strategy Pattern** – `ParkingStrategy` allows the slot-selection algorithm (first available, last available, etc.) to be swapped at runtime per floor.

## How It Works (Flow)

1. `VehicleService` creates a `Vehicle` instance via the appropriate factory based on type.
2. `ParkingManager.park()` delegates to `ParkingLot`, which finds an available floor and asks `ParkingFloor` to allocate a slot using its configured `ParkingStrategy`.
3. On success, a `ParkingResult` is returned and passed to `TickeGenerator` to issue a `Ticket`.
4. `ParkingManager.unpark()` uses the ticket's floor/slot info to free up the corresponding `ParkingSlot` and marks the ticket as expired.

## Known Issues / Improvement Areas

- `ParkingFloor.slotList` is never populated and `filledSlots` is never updated — slots need to be initialized in the constructor and counters maintained on park/unpark.
- Constructor argument order is inconsistent between `Vehicle` (`name, type, plateNumber`) and the factories (`type, name, plateNumber`), leading to swapped fields.
- `TickeGenerator` and `ParkingResult.vehicle` (unset before use) need fixes/typo correction (`TickeGenerator` → `TicketGenerator`).
- `ParkingLot` has no constructor/initializer for `floorList`.
- No input validation or exception handling for full lot/floor scenarios.

## Possible Extensions

- Add support for reserved slots, vehicle-size-based slot matching (e.g., bikes in car slots).
- Add payment/billing module on unpark.
- Persist state using a database instead of in-memory lists.
- Add unit tests for strategies and core flows.

## Tech Stack

- Java (Core OOP, Collections)