public class Main {

    public static void main(String[] args) {

                Car car = new Car("Toyota", "Vios", 2022);
        Motorcycle motorcycle =
            new Motorcycle("Honda", "Click", 2023);

                Truck truck = new Truck("Isuzu", "Elf", 2021);


               Vehicle[] vehicles = {
            car,
            motorcycle,
            truck
        };


                for (Vehicle vehicle : vehicles) {

            vehicle.displayInfo();

            vehicle.moveForward();

            vehicle.moveBackwards();

            vehicle.moveLeft();

            vehicle.moveRight();

            System.out.println("----------------------");
        }

    }
}