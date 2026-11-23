
class Counter {

    private int count;

    synchronized void increment() {
        count++;
    }

    int getCount() {
        return count;
    }

}

class CounterWorker extends Thread {

    Counter counter;

    CounterWorker(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        counter.increment();
    }

}

public class Main2 {

    public static void main(String[] args) {

        Counter counter = new Counter();

        CounterWorker w1 = new CounterWorker(counter);
        CounterWorker w2 = new CounterWorker(counter);

        w1.start();
        w2.start();

        try {
            w1.join();
            w2.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Total: " + counter.getCount());
    }
}
