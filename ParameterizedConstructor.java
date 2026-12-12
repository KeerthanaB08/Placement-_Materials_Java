class EcommerceProduct {
    String name;
    int price;
    String category;
    public EcommerceProduct(String name, int price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
    public void display() {
        System.out.println("Product Name:" + name);
        System.out.println("Price: $" + price);
        System.out.println("Category:" + category);
    }
}
public class ParameterizedConstructor {
    public static void main(String[]args) {
        EcommerceProduct product1 = new EcommerceProduct ("Laptop" , 10000, "Electronics");
        EcommerceProduct product2 = new EcommerceProduct ("Book" , 1000 ,  "Education");
        product1.display();
        product2.display();

    }
    
}
