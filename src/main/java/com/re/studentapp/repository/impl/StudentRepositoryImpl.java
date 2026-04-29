package com.re.studentapp.repository.impl;

import com.re.studentapp.model.Student;
import com.re.studentapp.repository.StudentRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepositoryImpl implements StudentRepository {
    private static final List<Student> students;

    static {
        students = new ArrayList<>();
        students.add(new Student(1L, "STU001", "Alice",
                "alice@gmail.com", "IT", 7.3));
        students.add(new Student(2L, "STU002", "Bob",
                "bob@gmail.com", "Economic", 9.1));
        students.add(new Student(3L, "STU003", "Charlie",
                "charlie@gmail.com", "Foreign", 8.5));
    }

    @Override
    public List<Student> findStudents() {
        return students;
    }

    @Override
    public Student findStudent(Long id) {
        return students.stream()
                        .filter(item -> item.getId().equals(id))
                        .findFirst().orElse(null);
    }

    @Override
    public void addStudent(Student student) {
        student.setId(students.size() + 1L);
        students.add(student);
    }

    @Override
    public void editStudent(Student student) {
        Student existingStudent = findStudent(student.getId());
        existingStudent.setId(student.getId());
        existingStudent.setStudentCode(student.getStudentCode());
        existingStudent.setFullName(student.getFullName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setMajor(student.getMajor());
        existingStudent.setGpa(student.getGpa());
    }

    @Override
    public void removeStudent(Long id) {
        students.removeIf(item -> item.getId().equals(id));
    }
}
