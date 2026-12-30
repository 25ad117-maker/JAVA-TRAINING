package collection;

import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    
    public int compareTo(Student student) {
        return Integer.compare(this.marks, student.marks);
    }
}

public class idsort {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(1, "Alice", 85));
        students.add(new Student(2, "Bob", 92));

        Collections.sort(students);

        for (Student student : students) {
            System.out.println(student.name + " - " + student.marks);
        }
    }
}


