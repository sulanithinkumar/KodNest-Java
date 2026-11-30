
import java.util.*;

class SafeRemoving {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Nithin");
        names.add("Sindhu");
        names.add("Sula");

        System.out.println(names);

        Iterator itr = names.iterator();

        while (itr.hasNext()) {
            if (itr.next().equals("Sula")) {
                itr.remove();
            }
        }
        System.out.println(names);
    }
}
