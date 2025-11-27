package org.example.sisdemo.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.sisdemo.dto.CreateStudentRequest;
import org.example.sisdemo.dto.StudentSubjectScoreResponse;
import org.example.sisdemo.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    public void createStudent(@Valid @RequestBody CreateStudentRequest request) {
        studentService.createStudent(request);
    }

    @GetMapping("/with-scores")
    public List<StudentSubjectScoreResponse> getAllStudentScores() {
        return studentService.getAllStudentScores();
    }
}
