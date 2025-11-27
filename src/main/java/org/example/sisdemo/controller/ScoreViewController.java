package org.example.sisdemo.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.sisdemo.dto.AddScoreRequest;
import org.example.sisdemo.repository.StudentRepository;
import org.example.sisdemo.repository.SubjectRepository;
import org.example.sisdemo.service.ScoreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/scores")
@RequiredArgsConstructor
public class ScoreViewController {
    private final ScoreService scoreService;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    @GetMapping("/new")
    public String showCreateScoreForm(Model model) {
        model.addAttribute("score", new AddScoreRequest());
        // Đổ danh sách student & subject cho dropdown
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("subjects", subjectRepository.findAll());
        return "score-form";
    }

    @PostMapping
    public String addScore(@Valid @ModelAttribute("score") AddScoreRequest request,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            // Nếu có lỗi thì phải đổ lại list dropdown
            model.addAttribute("students", studentRepository.findAll());
            model.addAttribute("subjects", subjectRepository.findAll());
            return "score-form";
        }

        scoreService.addScore(request);
        return "redirect:/"; // quay về trang list
    }
}
