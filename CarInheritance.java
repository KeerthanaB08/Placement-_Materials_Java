class Vehicle {
    String brand;
    int speed;
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
}
class Car extends Vehicle {
    int doors;
    public Car(String brand, int speed, int doors) {
        super(brand, speed);
        this.doors = doors;
    }
}
public class CarInheritance {
    public static void main(String[]args) {
        Car mycar = new Car("Toyota", 120, 4);
        System.out.println("Brand:" + mycar.brand);
        System.out.println("Speed:" + mycar.speed);
        System.out.println("Doors:" + mycar.doors);
    }
    
}
