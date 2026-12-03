
import java.util.ArrayList;

class Main1 {

    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(35);
        marks.add(40);
        marks.add(60);
        marks.add(50);
        marks.add(80);
        marks.add(90);

        System.out.println(marks);

        System.out.println("marks atleast 50...");
        marks.stream()
                .filter(mark -> mark >= 50)
                .forEach(mark -> System.out.println(mark));

        System.out.println("marks after adding bonus marks...");
        marks.stream()
                .map(mark -> mark + 5)
                .forEach(mark -> System.out.println(mark));

        System.out.println(marks);

    }
}
