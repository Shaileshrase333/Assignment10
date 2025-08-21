package Assignment10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", 85.5));
        students.add(new Student(102, "Anjali", 92.0));
        students.add(new Student(103, "Vikram", 85.5));
        students.add(new Student(104, "Sneha", 78.0));
        students.add(new Student(105, "Ravi", 90.0));


        Collections.sort(students);


        System.out.println("Sorted Students:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
