package com.springBootPractice.studentManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springBootPractice.studentManagement.entity.Student;
import com.springBootPractice.studentManagement.repository.StudentRepo;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    // Add Student
    public void addStudent(Student student) {

        studentRepo.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {

        return studentRepo.findAll();
    }

    // Get Student By Id
    public Student getStudentById(Long id) {

        return studentRepo.findById(id).orElse(null);
    }

    // Delete Student
    public void deleteStudent(Long id) {

        studentRepo.deleteById(id);
    }

    // Update Student
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = studentRepo.findById(id).orElse(null);

        if (existingStudent != null) {

            existingStudent.setName(student.getName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setCourse(student.getCourse());

            return studentRepo.save(existingStudent);
        }

        return null;
    }
}