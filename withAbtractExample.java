abstract class Shape {
    abstract void CalculateArea();
    }
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    void CalculateArea() {
        double area = 3.14 * radius *radius;
        System.out.println("Area of circle: " + area);
    }
}
class Rectangle extends Shape {
    double length, breadth;
    Rectangle(double length, double breadth ) {
        this.length = length;
        this.breadth = breadth;
    }
    void CalculateArea() {
        double area = length * breadth;
        System.out.println("Area of rectangle: " + area);
    }
}
public class withAbtractExample {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        s1.CalculateArea();
        Shape s2 = new Rectangle(23.9, 12.6);
        s2.CalculateArea();
    }
    
}
