package com.example.md05_session03_bai06.model;


import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(1, "Nguyen Van A", 20, "Hà Nội"));
        students.add(new Student(2, "Tran Thi B", 21, "Đà Nẵng"));
        students.add(new Student(3, "Le Van C", 22, "TP.HCM"));
    }

    public List<Student> getAll() {
        return students;
    }
}
