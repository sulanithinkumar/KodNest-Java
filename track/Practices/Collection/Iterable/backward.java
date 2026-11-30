
import java.util.*;

class backward {

    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);

        System.out.println(nums);

        ListIterator li = nums.listIterator();

        while (li.hasNext()) {
            li.next();
        }

        while (li.hasPrevious()) {
            System.out.print(li.previous() + " ");
        }
    }
}
