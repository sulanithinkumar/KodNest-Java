
class Main1 {

    public static void main(String[] args) {
        Demo d = () -> {
            {
                System.out.println("Inside display( ) called by Main1");
            }
        };

        d.display();
    }
}
