package org.example.sisdemo.repository;
import org.example.sisdemo.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
public interface SubjectRepository extends JpaRepository<Subject, Long>{
    Optional<Subject> findBySubjectCode(String subjectCode);
}
