class Payment {
    void pay(double amount) {
        System.out.println("Cash Payment: Rs" + amount);
    }
    void pay(double amount, String UpiID) {
        System.out.println("Amount: " + amount);
        System.out.println("UPI Payment: " + UpiID);
    }
    void pay( long cardNumber){
        System.out.println("Card Payment: " + cardNumber);
    }
}
public class OverloadExample {
    public static void main(String[]args) {
        Payment payment = new Payment();
        payment.pay(10000.0);
        payment.pay(5000.0, "keerthana@upi");
        payment.pay( 123456789012345L);
    }
    
}
