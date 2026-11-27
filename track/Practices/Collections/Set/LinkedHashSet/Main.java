
import java.util.*;

class Main {

    public static void main(String[] args) {
        Set<Integer> lhs = new LinkedHashSet<>();

        lhs.add(10);
        lhs.add(20);
        lhs.add(30);
        lhs.add(44);
        lhs.add(50);
        lhs.add(50);
        lhs.add(20);
        lhs.add(30);

        System.out.println(lhs);

    }
}
