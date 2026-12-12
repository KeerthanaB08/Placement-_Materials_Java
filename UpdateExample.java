import java.util.ArrayList;
public class UpdateExample {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(30);
        list.add(20);
        System.out.println("Original list: " + list);
        list.set(1,65);
        System.out.println("Updated list: " + list);
    }
}
