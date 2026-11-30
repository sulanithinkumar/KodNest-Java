
import java.util.*;

class Main {

    public static void main(String[] args) {
        ArrayList<Object> al = new ArrayList<>();

        al.add(20);
        al.add(30);
        al.add(50);
        al.add(60);
        al.add(70);
        al.add(10);
        al.add(25);

        System.out.println(al);

        System.out.println("Using for loop");

        for (int i = 0; i < al.size(); i++) {
            System.out.print(al.get(i) + " ");
        }
        System.out.println();

        System.out.println("Using adv for loop");
        for (Object x : al) {
            System.out.print(x + " ");
        }

        System.out.println("");
        System.out.println("Using Iterable");
        Iterator itr = al.iterator();

        while (itr.hasNext()) {
            System.out.print(itr.next() + " ");
        }
        System.out.println("");
    }
}
