package com.re.studentapp.controller;

import com.re.studentapp.model.Student;
import com.re.studentapp.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String getStudentListPage(Model model) {
        model.addAttribute("students", studentService.getStudents());
        return "student/list";
    }

    @GetMapping("/add")
    public String getStudentAddPage(Model model) {
        model.addAttribute("student", new Student());
        return "student/add";
    }

    @PostMapping("/add")
    public String postStudentAddPage(@ModelAttribute Student student) {
        studentService.addStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String getStudentEditPage(Model model, @PathVariable("id") Long id) {
        model.addAttribute("student", studentService.getStudent(id));
        return "student/edit";
    }

    @PostMapping("/edit")
    public String postStudentEditPage(@ModelAttribute Student student) {
        studentService.editStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/remove/{id}")
    public String getStudentListPage(@PathVariable("id") Long id) {
        studentService.removeStudent(id);
        return "redirect:/students";
    }
}
