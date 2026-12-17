
import java.util.ArrayList;

class Main2 {

    public static void main(String[] args) {

        ArrayList<Object> al = new ArrayList<>();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println(al);
        System.out.println(al.size());
        System.out.println(al.contains(300));
        System.out.println(al.contains(30));
        System.out.println(al.isEmpty());

        System.out.println(al.get(0));
        System.out.println(al.indexOf(20));

        al.add(30);
        System.out.println(al);

        System.out.println(al.indexOf(30));
        System.out.println(al.lastIndexOf(30));

        al.addFirst(5);
        System.out.println(al);
        al.addLast(60);
        System.out.println(al);
        al.remove(4);
        System.out.println(al);

        al.removeFirst();
        System.out.println(al);

        al.set(2, "Nithin");
        System.out.println(al);

        al.add(2, "Sindhu");
        System.out.println(al);

        System.out.println(al.size());

        ArrayList<Object> al2 = new ArrayList<>();

        al2.add(999);
        al2.add(888);
        al2.add(777);

        al.addAll(al2);

        System.out.println(al);

        al.remove(al.indexOf(888));
        System.out.println(al);

        al.clear();
        System.out.println(al);

    }
}
