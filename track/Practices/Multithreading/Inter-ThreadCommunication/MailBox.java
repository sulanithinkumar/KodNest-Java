
class MailBox {

    private boolean ready = false;

    synchronized void awaitReady() throws InterruptedException {

        while (!ready) {
            wait();
        }

        System.out.println("Mail Published");
    }

    synchronized void publish() {
        ready = true;
        notifyAll();
    }
}
