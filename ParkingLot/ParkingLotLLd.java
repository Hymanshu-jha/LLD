package ParkingLot;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

class ParkingResult {
    public int slotNumber;
    public int floorNumber;
    public int lotNumber;
    public Vehicle vehicle;
}

abstract class Person {
private String name;
private String contactNumber;

public Person(String name, String contactNumber) {
    this.name = name;
    this.contactNumber = contactNumber;
} 
public String getName() {
    return this.name;
}
public String getContactNumber() {
    return this.contactNumber;
}
} 


class Attendant extends Person {
    public Attendant(String name, String contactNumber) {
      super(name, contactNumber);
    }
}

class Admin extends Person {
    public Admin(String name, String contactNumber) {
      super(name, contactNumber);
    }
}

abstract class Vehicle {
    private String name;
    private String type;
    private String plateNumber;
    public Vehicle (String name, String type, String plateNumber) {
        this.name = name;
        this.type = type;
        this.plateNumber = plateNumber;
    } 
    public String getPlateNumber() {
        return this.plateNumber;
    }
}

class Bike extends Vehicle {
    public Bike(String name, String type, String plateNumber) {
        super(name, type, plateNumber);
    }
}
class Car extends Vehicle {
    public Car(String name, String type, String plateNumber) {
        super(name, type, plateNumber);
    }
}

class VehicleRegistry {

    private static final Map<String, VehicleFactory> registry =
        new HashMap<>();

    static {
        registry.put("CAR", new CarFactory());
        registry.put("BIKE", new BikeFactory());
    }

    public static VehicleFactory getFactory(String type) {
        return registry.get(type);
    }

}

abstract class VehicleFactory {
   public abstract Vehicle createVehicle(String type, String name, String plateNumner);
}

class CarFactory extends VehicleFactory {
   public Vehicle createVehicle(String type, String name, String plateNumner) {
    return new Car(type, name, plateNumner);
   }
}

class BikeFactory extends VehicleFactory {
   public Vehicle createVehicle(String type, String name, String plateNumner) {
    return new Bike(type, name, plateNumner);
   }
}


class VehicleService {
    // accepts vehicle details such as type, plateNumber, name
    // and then creates the vehicle
    public Vehicle getVehicle(String type, String plateNumber, String name) {
        VehicleFactory factory = VehicleRegistry.getFactory(type.toUpperCase());
        Vehicle vehicle = factory.createVehicle(type, name, plateNumber);
        return vehicle;
    } 
}


class ParkingSlot {
    public int slotNumber;
    public boolean occupied;
    public Vehicle vehicle;

    public ParkingSlot(int slotNumber, boolean status) {
        this.slotNumber = slotNumber;
        this.occupied = false;
    }
    
    public int park(Vehicle vehicle) {
        this.occupied = true;
        this.vehicle = vehicle;
        return this.slotNumber;
    }

    public boolean unpark() {
        if(occupied==false) return false;
        this.vehicle = null;
        this.occupied = false;
        return true;
    }
}

interface ParkingStrategy {
    ParkingSlot selectSlot(
        List<ParkingSlot> slotList,
        Vehicle vehicle
    );
}

class FirstAvailableSlotStrategy implements ParkingStrategy {
    @Override
    public ParkingSlot selectSlot(List<ParkingSlot> slotList, Vehicle vehicle) {
        for(ParkingSlot slot: slotList) {
            if(!slot.occupied) return slot;
        }
        return null;
    }
}

class LastAvailableSlotStrategy implements ParkingStrategy {
    @Override
    public ParkingSlot selectSlot(List<ParkingSlot> slotList, Vehicle vehicle) {
        ParkingSlot lastAvailable = null;
        for(ParkingSlot slot: slotList) {
            if(!slot.occupied) {
                lastAvailable = slot;
            }
        }
        return lastAvailable;
    }
}

class ParkingFloor {
    public int floorNumber;
    public int totalSlots;
    public int filledSlots;
    List<ParkingSlot> slotList;

    ParkingStrategy strategy;

    public ParkingFloor(int floorNumber, int totalSlots, ParkingStrategy strategy) {
       this.floorNumber = floorNumber;
       this.totalSlots = totalSlots;
       slotList = new ArrayList<>(totalSlots);
       this.strategy = strategy;
    }

    public void setParkingStrategy(ParkingStrategy strategy) {
       this.strategy = strategy;
    }

    public ParkingResult park(Vehicle vehicle) {
        // search for a slot to park
        ParkingSlot slot = strategy.selectSlot(slotList, vehicle);
        if(slot==null) return null;
        slot.park(vehicle);
        ParkingResult parkingResult = new ParkingResult();
        parkingResult.slotNumber = slot.slotNumber;
        parkingResult.floorNumber = this.floorNumber;
        return parkingResult;
    }

    public boolean unpark(int slot) {
        return slotList.get(slot-1).unpark();
    }
}


class ParkingLot {
    private List<ParkingFloor> floorList;
    public ParkingResult park(Vehicle vehicle) {
        // search empty floors and empty slots int them
        for(ParkingFloor floor: floorList) {
            if(floor.filledSlots==floor.totalSlots) 
                continue;
            ParkingResult parkingResult = floor.park(vehicle);
            return (parkingResult==null)?null:parkingResult; 
        }
        return null;
    }
    public boolean unpark(int floor, int slot) {
        return floorList.get(floor-1).unpark(slot-1);
    }
}




class ParkingManager {
    // park
    public void park(
        ParkingLot parkingLot, 
        Vehicle vehicle, 
        TickeGenerator ticketGenerator
    ) {
       ParkingResult parkingResult = parkingLot.park(vehicle);
       ticketGenerator.generateTicket(parkingResult);
    }
    // unpark
    public void unpark(ParkingLot parkingLot, Ticket ticket) {
       parkingLot.unpark(ticket.floorNumber, ticket.slotNumber);
       ticket.expired = true;
    }
}

class Ticket {
    public int lotNumber;
    public int floorNumber;
    public int slotNumber;
    public String plateNumber;
    public boolean expired;
    public Ticket() {
        expired = false;
    }
}

class TickeGenerator {
    public Ticket generateTicket(ParkingResult parkingResult) {
        Ticket ticket = new Ticket();
        ticket.slotNumber = parkingResult.slotNumber;
        ticket.floorNumber = parkingResult.floorNumber;
        ticket.plateNumber = parkingResult.vehicle.getPlateNumber();
        return ticket;
    }
}



public class ParkingLotLLd {
    public static void main(String[] args) {

    }
} 