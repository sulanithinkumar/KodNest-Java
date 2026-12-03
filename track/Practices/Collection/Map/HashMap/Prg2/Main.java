
import java.util.*;

class Main {

    public static void main(String[] args) {

        HashMap<Integer, Student> hm = new HashMap<>();

        Student s1 = new Student(101, "Nithin Kumar", 22);
        Student s2 = new Student(102, "Sindhu Muthuluri", 21);
        Student s3 = new Student(103, "Nindhu Sula", 5);

        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);

        System.out.println("Normal printing...");
        System.out.println(hm);
        System.out.println();

        System.out.println("Key Values...");

        Set keys = hm.keySet();
        Iterator itr = keys.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println();
        System.out.println("using adv For loop...");
        for (Integer key : hm.keySet()) {
            System.out.println(key);
        }

        System.out.println();
        System.out.println("Values...");
        Collection values = hm.values();
        Iterator value = values.iterator();

        while (value.hasNext()) {
            System.out.println(value.next());
        }

        System.out.println();
        System.out.println("using Adv For loop...");
        for (Student details : hm.values()) {
            System.out.println(details);

        }
        System.out.println();

        System.out.println("Key = Values...");
        Set entries = hm.entrySet();
        Iterator entry = entries.iterator();
        while (entry.hasNext()) {
            System.out.println(entry.next());
        }
        System.out.println();
        System.out.println("Using Adv for loop for keyValues...");

        for (Map.Entry<Integer, Student> data : hm.entrySet()) {
            System.out.println("key: " + data.getKey());
            System.out.println("Value: " + data.getValue());
            System.out.println("KeyValue: " + data);
        }

    }
}
