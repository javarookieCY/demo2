package com.example.demo2;
import com.example.demo2.student.Student;

public class Test {
    public static void main(String[] args) {
        Student student1 = new Student(1, "student1", "1234", "5678");
        Student student2 = new Student(2, "student2", "4321", "8765");
        student1 = student2;
        student1.setAccount("789548525855");
        System.out.println(Student.class);
    }
}
