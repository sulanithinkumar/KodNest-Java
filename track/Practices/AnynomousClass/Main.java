
class Main {

    public static void main(String[] args) {

        // class name is Anynomous class
        Demo d = new Demo() {
            void display1() {
                System.out.println("Inside display1( )");
            }

            void display2() {
                System.out.println("Inside display2( )");
            }
        };

        d.display1();
        d.display2();
    }
}
