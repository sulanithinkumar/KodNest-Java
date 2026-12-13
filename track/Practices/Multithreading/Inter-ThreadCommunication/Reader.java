
class Reader extends Thread {

    private MailBox mail;

    Reader(MailBox mail) {
        this.mail = mail;
    }

    @Override
    public void run() {

        try {

            mail.awaitReady();
            System.out.println("Mail readed");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
