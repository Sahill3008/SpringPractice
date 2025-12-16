package com.jsp.formviewControllerStudentCRUD.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jsp.formviewControllerStudentCRUD.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
