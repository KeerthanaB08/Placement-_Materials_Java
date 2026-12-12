import java.util.Scanner;

public class Calculator {
    public static void displayCalculatorTitle() {
        System.out.println("Arithmetic Calculator.");
    }
    public static void displayOperationMenu() {
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
    }
    public static void addition(int a, int b) {
        System.out.println("Result =" + (a + b));
    }
    public static void subtraction(int a, int b) {
        System.out.println("Result =" + (a - b));
    }
    public static void multiplication(int a, int b) {
        System.out.println("Result =" + (a * b));
    }
    public static void Division(int a, int b) {
        if(b == 0) {
            System.out.println("cannot divible Zero");
        }
        else{
            System.out.println("Result =" + (a / b));
        }
    }
    public static void showExitMessage() {
        System.out.println("Thank you....");
    }
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        displayCalculatorTitle();
        displayOperationMenu();
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        System.out.println("Enter a value:");
        int a = sc.nextInt();
        System.out.println("Enter b value:");
        int b = sc.nextInt();
        switch(choice) {
            case 1:
                addition(a, b);
                break;
            case 2:
                subtraction(a, b);
                break;
            case 3:
                multiplication(a,b);
                break;
            case 4:
                Division(a, b);
                break;
            default:
                System.out.println("Invalid operation");
        }
        showExitMessage();
        sc.close();
    }   
}
