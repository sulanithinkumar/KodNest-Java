
import java.util.*;

class Main1 {

    public static void main(String[] args) {

        ArrayDeque<Object> ad = new ArrayDeque<>();

        ad.add(10);
        ad.add(20);
        ad.add(30);
        ad.add(40);
        ad.add(50);

        System.out.println(ad); // add at last

        ad.addFirst(5);
        System.out.println(ad); // adds at first

        ad.addLast(60);
        System.out.println(ad); //  adds at last

        ad.offer(70);
        System.out.println(ad); // adds at last
        ad.offerLast(80);
        System.out.println(ad); // adds at last
        ad.offerFirst(2);
        System.out.println(ad); // adds at first

        ad.remove(); // remove at first 
        System.out.println(ad);
        ad.removeFirst();
        System.out.println(ad);
        ad.removeLast();
        System.out.println(ad);

        ad.poll(); // remove at first
        System.out.println(ad);
        ad.pollFirst();
        System.out.println(ad);
        ad.pollLast();
        System.out.println(ad);

        System.out.println(ad.peek());
        System.out.println(ad.peekLast());
        System.out.println(ad.peekFirst());

        System.out.println(ad);

        ad.clear();
        System.out.println(ad);

        // System.out.println(ad.remove());// throw Exception
        System.out.println(ad.poll()); // return null

    }
}
