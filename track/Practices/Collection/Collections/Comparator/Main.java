
import java.util.*;

class Main {

    public static void main(String[] args) {

        ArrayList<Student> studentList = new ArrayList<>();

        Student s1 = new Student(11, "Nithin", 94.5);
        Student s2 = new Student(13, "Abhi", 85.5);
        Student s3 = new Student(14, "Bittu", 92.5);
        Student s4 = new Student(12, "Sindhu", 92.5);
        Student s5 = new Student(15, "Arjun", 80.5);

        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        studentList.add(s5);

        System.out.println(studentList);

        SortingHelper sh = new SortingHelper();
        Collections.sort(studentList, sh);
        System.out.println(studentList);
    }
}
