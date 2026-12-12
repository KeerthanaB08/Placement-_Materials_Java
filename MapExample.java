import java.util.HashMap;
public class MapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> num = new HashMap<>();
        num.put(1, "Keerthu");
        num.put(2, "Tamil");
        num.put(3, "Jan");
        num.put(4, "Deeshi");
        System.out.println(num);
        System.out.println("Student of 1: " + num.get(1));
        System.out.println(num.containsKey(5));
        System.out.println(num.containsValue("Jan"));

    }
}
