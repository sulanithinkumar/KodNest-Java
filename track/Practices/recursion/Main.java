
class Main {

    public static void main(String[] args) {
        System.out.println(sum(5));
        System.out.println(product(5));
    }

    static int sum(int n) {
        if (n == 0) {
            return 0;
        }

        return n + sum(n - 1);
    }

    static int product(int n) {
        if (n == 0) {
            return 1;
        }

        return n * product(n - 1);
    }
}
