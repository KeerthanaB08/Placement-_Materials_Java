import java.util.ArrayList;

public class CopyExample {
    public static void main(String[] args) {
        ArrayList<Integer> original = new ArrayList<>();
        original.add(10);
        original.add(45);
        original.add(78);
        ArrayList<Integer> copy = new ArrayList<>(original);
        System.out.println("Original : " + original);
        System.out.println("Copy : " + copy);
}
    }

