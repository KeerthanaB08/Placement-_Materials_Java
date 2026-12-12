import java.util.ArrayList;
public class RemoveExample {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("Keerthu");
        name.add("Tamil");
        name.add("Deeshi");
        name.remove("Deeshi");
        System.out.println(name);
    }
}
