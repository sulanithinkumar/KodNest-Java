
import java.util.*;

class BinarySearch {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println(al);

        int index = Collections.binarySearch(al, 40);

        System.out.println("Element found at " + index);

        System.out.println(Collections.binarySearch(al, 15));

    }
}
