import java.util.ArrayList;
public class AddExample {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(30);
        list.add(20);
        list.add(1,79);
        list.add(4,90);
        System.out.println(list);
    }
}
