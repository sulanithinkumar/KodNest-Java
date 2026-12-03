
import java.util.*;

class Main {

    public static void main(String[] args) {

        HashMap<Integer, Integer> hm = new HashMap<>();

        hm.put(1, 100);
        hm.put(2, 200);
        hm.put(3, 300);
        hm.put(4, 400);
        hm.put(5, 400);
        hm.put(6, 600);
        hm.put(6, 700);

        System.out.println(hm);

        System.out.println(hm.get(2));
        System.out.println(hm.get(10));

        System.out.println(hm.containsKey(1));
        System.out.println(hm.containsKey(9));

        System.out.println(hm.size());

    }
}
