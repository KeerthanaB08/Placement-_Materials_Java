import java.util.ArrayList;

public class MergeExample {
    public static void main(String[] args) {
        ArrayList<Integer> first = new ArrayList<>();
        first.add(10);
        first.add(54);
        ArrayList<Integer> second = new ArrayList<>();
        second.add(90);
        second.add(25);
        first.addAll(second);
        second.addAll(first);
        System.out.println(first);
        System.out.println(second);
    }
}

