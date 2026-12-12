import java.util.ArrayList;
public class ContainExample {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("Keerthu");
        name.add("Tamil");
        name.add("Deeshi");
        if(name.contains("Jan")){
        System.out.println("Students found.");
        }
        else {
            System.out.println("Students not found.");
        }
    }
    
}
