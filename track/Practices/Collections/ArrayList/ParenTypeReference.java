
import java.util.*;

class ParentTypeReference {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        List<String> al = new ArrayList<>();

        al.add("nithin");
        al.add("sindhu");
        al.add("kumar");

        System.out.println(al);

        al.add(1, "kumar");
        System.out.println(al);

        al.set(2, "Muthuluri");
        System.out.println(al);

        al.remove(al.size() - 1);
        System.out.println(al);

    }
}
