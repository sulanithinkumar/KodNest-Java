
import java.util.*;

class Main {

    public static void main(String[] args) {
        ArrayDeque<Object> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println(stack);

        stack.pop();
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);

        stack.add(45);
        System.out.println(stack);

    }
}
