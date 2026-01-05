package com.example.main;

import com.example.dao.StudentDao;
import com.example.entity.Student;

public class App {

    public static void main(String[] args) {

        StudentDao dao = new StudentDao();
        System.out.println("INSERT");

        Student s1 = new Student("ram", "ram@gmail.com");
        int newId = dao.insertStudent(s1);
        System.out.println("New Item Inserted " + newId);

        Student s2 = new Student("sam", "sa@gmail.com");
        int newId2 = dao.insertStudent(s2);
        System.out.println("New Item Inserted " + newId2);
    }
}
