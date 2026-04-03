package com.quiz.service;

import com.quiz.dto.AnswerDTO;
import com.quiz.entity.Question;
import com.quiz.repository.QuestionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuestionRepository repo;

    // Get all questions
    public List<Question> getAllQuestions() {
        return repo.findAll();
    }

    // Calculate score
    public int calculateScore(List<AnswerDTO> answers) {

        int score = 0;

        for (AnswerDTO ans : answers) {

            Question q = repo.findById(ans.getQuestionId()).orElse(null);

            if (q != null && q.getCorrectAnswer().equalsIgnoreCase(ans.getAnswer())) {
                score++;
            }
        }

        return score;
    }
}