
import java.util.Comparator;

class SortingHelper implements Comparator<Student> {

    @Override
    public int compare(Student obj1, Student obj2) {
        //Ascending order
        return obj1.roll - obj2.roll;
    }

    // @Override
    // public int compare(Student obj1, Student obj2) {
    //     //Descending order
    //     return obj2.roll - obj1.roll;
    // }
}
