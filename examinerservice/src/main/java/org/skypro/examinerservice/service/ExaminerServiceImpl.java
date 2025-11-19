package org.skypro.examinerservice.service;

import org.skypro.examinerservice.model.Question;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;


@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;


    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Количество вопросов должно быть положительным числом");
        }
        if (questionService.getAll().size() < amount) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Укажите меньшее количество вопросов.");
        }
        Set<Question> randomQuestions = new HashSet<>();
        while (randomQuestions.size() < amount) {
            randomQuestions.add(questionService.getRandomQuestion());
        }
        return randomQuestions;
    }
}

