import java.util.ArrayList;

public class IndexExample {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("Keerthu");
        name.add("Tamil");
        name.add("Deeshi");
        int index1 = name.indexOf("Tamil");
        int index2 = name.indexOf("Priya");
        System.out.println("Index of Tamil : " + index1);
        System.out.println("Index of Priya : " + index2);
    }
}
