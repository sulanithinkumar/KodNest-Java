
class Main2 {

    public static void main(String[] args) {
        Demo d = () -> System.out.println("Inside display( ) called by Main2");

        d.display();
    }
}
