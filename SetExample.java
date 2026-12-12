import java.util.HashSet;

public class SetExample {
    public static void main(String[] args) {
        HashSet <String> emails = new HashSet<>();
        emails.add("keerthu@gmail.com");
        emails.add("tamil@gmail.com");
        emails.add("deeshi@gmail.com");
        System.out.println(emails.add("jan@gmail.com"));
        System.out.println(emails.add("keerthu@gmail.com"));
    }
}
