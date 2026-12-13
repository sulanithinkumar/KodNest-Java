
class Main {

    public static void main(String[] args) {

        MailBox mail = new MailBox();

        Reader read = new Reader(mail);

        read.start();
        mail.publish();

        try {
            read.join();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Done");
    }
}
