package com.re.studentapp.service.impl;

import com.re.studentapp.model.Student;
import com.re.studentapp.repository.StudentRepository;
import com.re.studentapp.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getStudents() {
        return studentRepository.findStudents();
    }

    @Override
    public Student getStudent(Long id) {
        return studentRepository.findStudent(id);
    }

    @Override
    public void addStudent(Student student) {
        studentRepository.addStudent(student);
    }

    @Override
    public void editStudent(Student student) {
        studentRepository.editStudent(student);
    }

    @Override
    public void removeStudent(Long id) {
        studentRepository.removeStudent(id);
    }
}
