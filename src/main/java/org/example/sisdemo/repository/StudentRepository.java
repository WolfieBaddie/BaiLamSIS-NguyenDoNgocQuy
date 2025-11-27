package org.example.sisdemo.repository;

import org.example.sisdemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByStudentCode(String studentCode);
}
