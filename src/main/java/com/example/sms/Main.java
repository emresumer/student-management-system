package com.example.sms;

import java.util.List;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        dao.createTableIfNotExists();

        dao.addStudent(new Student(1, "John", "Doe", 20));

        java.util.List<Student> students = dao.getAllStudents();

        for   (Student s : students) {
            System.out.println(s.getId() + " " + s.getName() + " " + s.getSurname() + " " + s.getAge());
        }
    }
}
