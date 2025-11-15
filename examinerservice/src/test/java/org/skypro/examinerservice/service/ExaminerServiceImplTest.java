package org.skypro.examinerservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.examinerservice.model.Question;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {
    @Mock
    private QuestionService questionService;
    @InjectMocks
    private ExaminerServiceImpl examinerService;


    @Test
    void getQuestions_WhenAmountIsPositive_ThenReturnCorrectAmountOfQuestions() {
        int amount = 1;
        Set<Question> mockQuestions = Set.of(
                new Question("Java вопрос 1", "Ответ 1"),
                new Question("Java вопрос 2", "Ответ 2"),
                new Question("ava вопрос 3", "Ответ 3")
        );
        when(questionService.getAll()).thenReturn(mockQuestions);
        when(questionService.getRandomQuestion())
                .thenReturn(new Question("Java вопрос 1", "Ответ 1"))
                .thenReturn(new Question("Java вопрос 2", "Ответ 2"))
                .thenReturn(new Question("ava вопрос 3", "Ответ 3"));

        Collection<Question> result = examinerService.getQuestions(amount);
        assertNotNull(result);
        assertEquals(amount, result.size());

        verify(questionService, times(1)).getAll();
        verify(questionService, times(amount)).getRandomQuestion();
    }

    @Test
    void getQuestions_WhenAmountIsNegative_ThenThrowException() {
        int amount = -1;

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(amount));
        assertEquals("400 BAD_REQUEST \"Количество вопросов должно быть положительным числом\"",
                exception.getMessage());
        verify(questionService, never()).getAll();
        verify(questionService, never()).getRandomQuestion();
    }

    @Test
    void getQuestions_WhenAmountExceedsAvailable_ThenThrowException() {
        int available = 3;
        int amount = available + 1;
        Set<Question> mockQuestions = Set.of(
                new Question("Java вопрос 1", "Ответ 1"),
                new Question("Java вопрос 2", "Ответ 2"),
                new Question("ava вопрос 3", "Ответ 3")
        );

        when(questionService.getAll()).thenReturn(mockQuestions);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(amount));
        assertEquals("400 BAD_REQUEST \"Укажите меньшее количество вопросов.\"",
                exception.getMessage());

        verify(questionService, times(1)).getAll();
        verify(questionService, never()).getRandomQuestion();
    }
}