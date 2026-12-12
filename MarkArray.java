public class MarkArray {
    public static void main(String[]args) {
        int[] marks = {85, 98, 87, 90, 88};
        int sum = 0;
        for(int i = 0; i < marks.length; i++) {
            System.out.println("Marks of students " + (i + 1) + ":" + marks[i]);
            sum += marks[i];
        }
        double average = (double) sum / marks.length;
        System.out.println("Sum of marks: " + sum);
        System.out.println("Average of marks: " + average);
    }
}
