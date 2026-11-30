
import java.util.*;

class Main {

    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(100);
        ts.add(20);
        ts.add(125);
        ts.add(200);
        ts.add(32);
        ts.add(65);

        System.out.println(ts);

        System.out.println(ts.headSet(100));
        System.out.println(ts.headSet(100, true));

        System.out.println(ts.tailSet(100));
        System.out.println(ts.tailSet(100, false));

        System.out.println(ts.higher(100));
        System.out.println(ts.higher(35));
        System.out.println(ts.higher(0));
        System.out.println(ts.higher(200));

        System.out.println(ts.lower(100));
        System.out.println(ts.lower(25));
        System.out.println(ts.lower(250));
        System.out.println(ts.lower(20));
        System.out.println(ts);

        System.out.println(ts.ceiling(125));
        System.out.println(ts.ceiling(70));
        System.out.println(ts.ceiling(250));

        System.out.println(ts.floor(100));
        System.out.println(ts.floor(70));
        System.out.println(ts.floor(250));
        System.out.println(ts.floor(15));

    }
}
