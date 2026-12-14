
class Main {

    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread is running");
            }
        });

        t.setDaemon(true);
        t.start();
        System.out.println("Main thread finished");
    }
}
