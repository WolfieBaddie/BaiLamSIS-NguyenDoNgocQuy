package org.example.sisdemo.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.sisdemo.dto.CreateStudentRequest;
import org.example.sisdemo.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentViewController {
    private final StudentService studentService;

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new CreateStudentRequest());
        return "student-form"; // templates/student-form.html
    }

    @PostMapping
    public String createStudent(@Valid @ModelAttribute("student") CreateStudentRequest request,
                                BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "student-form";
        }
        studentService.createStudent(request);
        return "redirect:/"; // quay về trang list
    }
}
