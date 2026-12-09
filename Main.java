public class Main {

    public static void performService(Serviceable item) {
        item.service();
    }

    public static void main(String[] args) {

        Car car = new Car("Toyota", "Vios", 2022);

        Motorcycle motorcycle =
            new Motorcycle("Honda", "Click", 2023);

        Truck truck =
            new Truck("Isuzu", "Elf", 2021);

        Printer printer = new Printer();

        Vehicle[] vehicles = {
            car, motorcycle, truck
        };

        System.out.println("===== VEHICLE INFORMATION =====");

        for (Vehicle vehicle : vehicles) {

            vehicle.displayInfo();

            vehicle.moveForward();
            vehicle.moveBackwards();
            vehicle.moveLeft();
            vehicle.moveRight();

            System.out.println("----------------------");
        }

        Serviceable[] items = {
            car, motorcycle, truck, printer
        };

        System.out.println("\n===== SERVICE INFORMATION =====");

        for (Serviceable item : items) {
            performService(item);
        }
    }
}
