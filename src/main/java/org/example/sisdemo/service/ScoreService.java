package org.example.sisdemo.service;
import lombok.RequiredArgsConstructor;
import org.example.sisdemo.dto.AddScoreRequest;
import org.example.sisdemo.entity.Student;
import org.example.sisdemo.entity.StudentScore;
import org.example.sisdemo.entity.Subject;
import org.example.sisdemo.repository.StudentRepository;
import org.example.sisdemo.repository.StudentScoreRepository;
import org.example.sisdemo.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ScoreService {
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final StudentScoreRepository studentScoreRepository;

    public void addScore(AddScoreRequest request) {
        // Lấy student theo ID
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Lấy subject theo ID
        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        StudentScore score = StudentScore.builder()
                .student(student)
                .subject(subject)
                .score1(request.getScore1())
                .score2(request.getScore2())
                .build();

        studentScoreRepository.save(score);
    }
}
