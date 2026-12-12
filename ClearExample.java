import java.util.ArrayList;

public class ClearExample {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("Keerthu");
        name.add("Tamil");
        name.add("Deeshi");
        System.out.println("Before : " + name);
        name.clear();
        System.out.println("After : " + name);
    }
}
