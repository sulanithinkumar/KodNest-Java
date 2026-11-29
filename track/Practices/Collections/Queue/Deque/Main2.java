
import java.util.*;

class Main2 {

    public static void main(String[] args) {
        ArrayDeque<Object> ad = new ArrayDeque<>();

        ad.offer("Nithin");
        ad.offer("Kumar");
        ad.offer("Sula");
        ad.offer("Sindhu");
        ad.offer("Muthuluri");

        while (!ad.isEmpty()) {
            System.out.println(ad.poll());
        }
    }
}
