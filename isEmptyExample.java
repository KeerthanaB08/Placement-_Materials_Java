import java.util.ArrayList;

public class isEmptyExample {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("Keerthu");
        name.add("Tamil");
        name.add("Deeshi");
        if(name.isEmpty()) {
            System.out.println("List is Empty.");
        }
        else{
            System.out.println("List contains Data.");
        }
    }
}
