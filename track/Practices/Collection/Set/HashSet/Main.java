
import java.util.*;

class Main {

    public static void main(String[] args) {
        Set<Integer> hs = new HashSet<>();

        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(40);
        hs.add(50);
        hs.add(50);
        hs.add(20);
        hs.add(30);

        System.out.println(hs); // Insertation order is not followed by HashSet

        hs.remove(50);
        System.out.println(hs);

    }
}
