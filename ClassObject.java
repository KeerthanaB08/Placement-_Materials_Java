class SmartPhone {
    String brand;
    String model;
    int storage;
    void displayDetails(){
        System.out.println(brand + " " + model + " with " + storage + " GB Storage " );
    }
}
public class ClassObject {
    public static void main(String[]args) {
        SmartPhone phone1 = new SmartPhone();
        phone1.brand = "Vivo";
        phone1.model = "V70";
        phone1.storage = 128;
        SmartPhone phone2 = new SmartPhone();
        phone2.brand = "Samsung";
        phone2.model = "A34";
        phone2.storage = 264;
        phone1.displayDetails();
        phone2.displayDetails();
    }
    
}
