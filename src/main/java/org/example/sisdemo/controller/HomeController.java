package org.example.sisdemo.controller;
import lombok.RequiredArgsConstructor;
import org.example.sisdemo.dto.StudentSubjectScoreResponse;
import org.example.sisdemo.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final StudentService studentService;

    // Trang chủ: hiển thị danh sách student + subject + grade
    @GetMapping({"/", "/students/scores"})
    public String listScores(Model model) {
        List<StudentSubjectScoreResponse> items = studentService.getAllStudentScores();
        model.addAttribute("items", items);
        return "index"; // map tới templates/index.html
    }
}
