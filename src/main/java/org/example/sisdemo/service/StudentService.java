package org.example.sisdemo.service;
import lombok.RequiredArgsConstructor;
import org.example.sisdemo.dto.CreateStudentRequest;
import org.example.sisdemo.dto.StudentSubjectScoreResponse;
import org.example.sisdemo.entity.Student;
import org.example.sisdemo.entity.StudentScore;
import org.example.sisdemo.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {
    private final StudentRepository studentRepository;

    public void createStudent(CreateStudentRequest request) {
        Student student = Student.builder()
                .studentCode(request.getStudentCode())
                .fullName(request.getFullName())
                .address(request.getAddress())
                .build();
        studentRepository.save(student);
    }

    public List<StudentSubjectScoreResponse> getAllStudentScores() {
        List<Student> students = studentRepository.findAll();
        List<StudentSubjectScoreResponse> result = new ArrayList<>();

        for (Student st : students) {
            if (st.getScores() == null || st.getScores().isEmpty()) continue;

            for (StudentScore sc : st.getScores()) {
                double gradeValue = calcGrade(sc);

                StudentSubjectScoreResponse dto = StudentSubjectScoreResponse.builder()
                        .studentCode(st.getStudentCode())
                        .studentName(st.getFullName())
                        .subjectCode(sc.getSubject().getSubjectCode())
                        .subjectName(sc.getSubject().getSubjectName())
                        .credit(sc.getSubject().getCredit())
                        .score1(sc.getScore1())
                        .score2(sc.getScore2())
                        .gradeValue(gradeValue)
                        .gradeLetter(convertGradeLetter(gradeValue))
                        .build();

                result.add(dto);
            }
        }

        return result;
    }

    // 0.3 * score1 + 0.7 * score2
    private double calcGrade(StudentScore sc) {
        double s1 = sc.getScore1() != null ? sc.getScore1().doubleValue() : 0.0;
        double s2 = sc.getScore2() != null ? sc.getScore2().doubleValue() : 0.0;
        return 0.3 * s1 + 0.7 * s2;
    }

    // Quy đổi A/B/D/F
    private String convertGradeLetter(double gradeValue) {
        if (gradeValue >= 8.0) return "A";
        if (gradeValue >= 6.0) return "B";
        if (gradeValue >= 4.0) return "D";
        return "F";
    }
}
