
import java.util.HashSet;

class StudentApp {

    public static void main(String[] args) {

        Student s1 = new Student(11, "Nithin");
        Student s2 = new Student(12, "Sindhu");
        Student s3 = new Student(11, "Nithin");

        // System.out.println(s1.equals(s2));
        // System.out.println(s1.equals(s3));
        HashSet<Object> hashset = new HashSet<>();

        hashset.add(s1);
        hashset.add(s2);
        hashset.add(s3);

        System.out.println(hashset);

    }
}
