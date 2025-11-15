package org.skypro.examinerservice.controller;

import org.skypro.examinerservice.model.Question;
import org.skypro.examinerservice.service.ExaminerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class ExamController {
    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping("/exam/get/{amount}")
    public Collection<Question> getAmountOfQuestions(@PathVariable int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Количество выбранных вопросов должно быть положительным.");
        }
        return examinerService.getQuestions(amount);
    }
}

