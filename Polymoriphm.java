class AreaCalculator {
    int area(int side) {
        return side * side;
    }
    int area(int length, int breadth) {
        return length * breadth;
    }
    double area(double radius) {
        return 3.14 * radius * radius;
    }
}
public class Polymoriphm {
    public static void main(String[]args) {
        AreaCalculator calc = new AreaCalculator();
        System.err.println(calc.area(5));
        System.err.println(calc.area(10, 5));
        System.err.println(calc.area(10.89));
        
    }
    
}
