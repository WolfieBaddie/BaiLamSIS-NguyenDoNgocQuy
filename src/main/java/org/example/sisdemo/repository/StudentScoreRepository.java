package org.example.sisdemo.repository;
import org.example.sisdemo.entity.Student;
import org.example.sisdemo.entity.StudentScore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface StudentScoreRepository extends JpaRepository<StudentScore, Long> {
    List<StudentScore> findByStudent(Student student);
}
