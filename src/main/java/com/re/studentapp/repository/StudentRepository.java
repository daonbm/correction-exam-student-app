package com.re.studentapp.repository;

import com.re.studentapp.model.Student;

import java.util.List;

public interface StudentRepository {
    List<Student> findStudents();
    Student findStudent(Long id);
    void addStudent(Student student);
    void editStudent(Student student);
    void removeStudent(Long id);
}
