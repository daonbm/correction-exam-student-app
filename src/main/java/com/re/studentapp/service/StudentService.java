package com.re.studentapp.service;

import com.re.studentapp.model.Student;

import java.util.List;

public interface StudentService {
    List<Student> getStudents();
    Student getStudent(Long id);
    void addStudent(Student student);
    void editStudent(Student student);
    void removeStudent(Long id);
}
