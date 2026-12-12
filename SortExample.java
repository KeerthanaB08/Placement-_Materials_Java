import java.util.ArrayList;
import java.util.Collections;

public class SortExample {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(30);
        list.add(20);
        Collections.sort(list);
        System.out.println("Ascending Order : " + list);
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Descending Order : " + list);

}
}
