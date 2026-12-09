public class Car extends Vehicle {
    public Car(String brand, String model, int year) {
        super(brand, model, year);
    }

        public void moveForward() {
        System.out.println("A car moves forward.");
    }

    // Move Backwards
    @Override
    public void moveBackwards() {
        System.out.println("A car moves backwards.");
    }

 
    @Override
    public void moveLeft() {
        System.out.println("A car moves left.");
    }

       @Override
    public void moveRight() {
        System.out.println("A car moves right.");
    }

}