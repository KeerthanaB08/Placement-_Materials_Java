public class WithMethod {
    public static void displayWelcome() {
        System.out.println("Welcome to Python.");
        System.out.println("Welcome to java.");
        System.out.println("Welcome to C.");
    }
    public static int calculateTotal(int a, int b) {
        return a + b;
    }
    public static void main(String[]args) {
         displayWelcome();
         int total = calculateTotal(5, 90);
         System.out.println("The total is:" + total);
       
        System.out.println("Your class is started");
    }
    
}
