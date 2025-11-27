package org.example.sisdemo.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.sisdemo.dto.AddScoreRequest;
import org.example.sisdemo.service.ScoreService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scores")
@RequiredArgsConstructor
public class ScoreController {
    private final ScoreService scoreService;

    @PostMapping
    public void addScore(@Valid @RequestBody AddScoreRequest request) {
        scoreService.addScore(request);
    }
}
