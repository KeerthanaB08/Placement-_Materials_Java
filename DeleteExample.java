import java.util.ArrayList;
public class DeleteExample {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(30);
        list.add(20);
        System.out.println("Original list: " + list);
        list.add(2,45);
        System.out.println("Added list: " + list);
        list.set(3, 67);
        System.out.println("Updated list: " + list);
        list.remove(3);
        list.remove(Integer.valueOf(30));
        System.out.println("After deletion list: " + list);
    }
}
