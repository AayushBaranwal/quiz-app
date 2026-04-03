package com.quiz.controller;

import com.quiz.dto.AnswerDTO;
import com.quiz.entity.Question;
import com.quiz.service.QuizService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
@CrossOrigin
public class QuizController {

    @Autowired
    private QuizService service;

    // API 1: Get all questions
    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return service.getAllQuestions();
    }

    // API 2: Submit answers & get score
    @PostMapping("/submit")
    public int submitQuiz(@RequestBody List<AnswerDTO> answers) {
        return service.calculateScore(answers);
    }
}