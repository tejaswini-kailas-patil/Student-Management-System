package com.springBootPractice.studentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springBootPractice.studentManagement.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long>{

}
