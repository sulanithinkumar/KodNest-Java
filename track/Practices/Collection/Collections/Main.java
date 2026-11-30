
import java.util.ArrayList;
import java.util.Collections;

class Main {

    public static void main(String[] args) {

        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(50);
        marks.add(20);
        marks.add(10);
        marks.add(30);
        marks.add(40);

        System.out.println(marks);
        System.out.println("Afer sorting...");

        Collections.sort(marks);
        System.out.println(marks);

        System.out.println("Max: " + Collections.max(marks));
        System.out.println("Min: " + Collections.min(marks));

        Collections.reverse(marks);
        System.out.println(marks);
    }
}
