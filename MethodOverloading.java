class Calculator {
    void add(int a, double b) {
        System.out.println("Sum: " + (a + b));
    }
    void add(double a, int b) {
        System.out.println("Sum: " + (a + b));
    }
 }
 public class MethodOverloading {
    public static void main(String[]args) {
        Calculator calc = new Calculator();
        calc.add(5, 10.2);
        calc.add(5.8, 10);
    }
 }