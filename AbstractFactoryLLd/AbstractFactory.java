package AbstractFactoryLLd;

class Vehicle {}
class Ticket {}

class Car extends Vehicle {}
class Bus extends Vehicle {}

class SmartCar extends Car {}
class SmartBus extends Bus {}

class StandardCar extends Car {}
class StandardBus extends Bus {}

class SmartTicket extends Ticket {}
class StandardTicket extends Ticket {}

abstract class VehicleFactory {
    public abstract Car createCar();
    public abstract Bus createBus();
}

class SmartVehicleFactory extends VehicleFactory {
    public Car createCar() {
        return new SmartCar();
    }

    public Bus createBus() {
        return new SmartBus();
    }
}

class StandardVehicleFactory extends VehicleFactory {
    public Car createCar() {
        return new StandardCar();
    }

    public Bus createBus() {
        return new StandardBus();
    }
}

abstract class ParkingFactory {
    public abstract VehicleFactory createVehicleFactory();
    public abstract Ticket createTicket();
}

class SmartParkingFactory extends ParkingFactory {
    public VehicleFactory createVehicleFactory() {
        return new SmartVehicleFactory();
    }

    public Ticket createTicket() {
        return new SmartTicket();
    }
}

class StandardParkingFactory extends ParkingFactory {
    public VehicleFactory createVehicleFactory() {
        return new StandardVehicleFactory();
    }

    public Ticket createTicket() {
        return new StandardTicket();
    }
}

public class AbstractFactory {
    public static void main(String[] args) {

        ParkingFactory factory = new SmartParkingFactory();

        VehicleFactory vehicleFactory = factory.createVehicleFactory();

        Car car = vehicleFactory.createCar();
        Bus bus = vehicleFactory.createBus();

        Ticket ticket = factory.createTicket();

        System.out.println(car.getClass().getSimpleName());
        System.out.println(bus.getClass().getSimpleName());
        System.out.println(ticket.getClass().getSimpleName());
    }
}

