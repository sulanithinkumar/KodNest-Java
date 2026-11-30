
import java.util.PriorityQueue;

class Main {

    public static void main(String[] args) {
        PriorityQueue<Object> pq = new PriorityQueue<>();

        pq.add(10);
        pq.add(20);
        pq.add(55);
        pq.add(32);
        pq.add(48);
        pq.add(5);
        pq.add(40);

        System.out.println(pq);

        while (!pq.isEmpty()) {
            System.out.println(pq.remove()); // least element have more priority
        }
    }
}
