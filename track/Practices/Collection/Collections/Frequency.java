
import java.util.*;

class Frequency {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        al.add(20);
        al.add(20);
        al.add(550);

        System.out.println(al);
        System.out.println(Collections.frequency(al, 20));
    }
}
