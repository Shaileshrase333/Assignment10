package Assignment10;

public class Student implements Comparable<Student> {
    int id;
    String name;
    double marks;


    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }


    public int compareTo(Student other) {

        if (this.marks > other.marks) {
            return -1; // Descending order
        } else if (this.marks < other.marks) {
            return 1;
        } else {

            return this.name.compareTo(other.name);
        }
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}
