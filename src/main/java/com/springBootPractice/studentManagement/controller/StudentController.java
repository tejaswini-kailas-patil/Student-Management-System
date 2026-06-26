package com.springBootPractice.studentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.springBootPractice.studentManagement.entity.Student;
import com.springBootPractice.studentManagement.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Home Page - Display All Students
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("students", studentService.getAllStudents());

        return "index";
    }

    // Open Add Student Form
    @GetMapping("/student/add")
    public String showAddForm(Model model) {

        model.addAttribute("student", new Student());

        return "add-student";
    }

    // Save Student
    @PostMapping("/student/save")
    public String saveStudent(@ModelAttribute Student student) {

        studentService.addStudent(student);

        return "redirect:/";
    }

    // Delete Student
    @GetMapping("/student/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return "redirect:/";
    }

    // Open Edit Student Form
    @GetMapping("/student/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {

        Student student = studentService.getStudentById(id);

        model.addAttribute("student", student);

        return "edit-student";
    }

    // Update Student
    @PostMapping("/student/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute Student student) {

        studentService.updateStudent(id, student);

        return "redirect:/";
    }
}