
class Student implements Comparable<Student> {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + "-" + name + "-" + marks;
    }

    @Override
    public int compareTo(Student obj) {
        if (this.roll > obj.roll) {
            return 1;
        } else if (this.roll < obj.roll) {
            return -1;
        } else {
            return this.name.compareTo(obj.name);
        }
    }
    // @Override
    // public int compareTo(Student obj) {
    //     //shortcut way
    //     return this.roll - obj.roll;
    // }
    // @Override
    // public int compareTo(Student obj) {
    //     // sorting in descending order
    //     return obj.roll - this.roll;
    // }

}
