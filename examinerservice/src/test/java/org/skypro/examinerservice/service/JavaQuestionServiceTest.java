package org.skypro.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.examinerservice.model.Question;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {

    private JavaQuestionService javaQuestionService;


    @BeforeEach
    void setUp() {
        javaQuestionService = new JavaQuestionService();

    }

    @Test
    void add_ShouldAddNewQuestionAndReturnIt() {
        String question = "Вопрос";
        String answer = "Ответ";

        Question result = javaQuestionService.add(question, answer);

        assertNotNull(result);
        assertEquals(question, result.getQuestion());
        assertEquals(answer, result.getAnswer());

        Collection<Question> allQuestions = javaQuestionService.getAll();
        assertTrue(allQuestions.contains(result));
    }

    @Test
    void remove_ShouldRemoveQuestionIfAvailable() {
        String question = "Вопрос";
        String answer = "Ответ";

        javaQuestionService.add(question, answer);
        Question result = javaQuestionService.remove(question, answer);

        assertNotNull(result);
        assertEquals(question, result.getQuestion());
        assertEquals(answer, result.getAnswer());
    }

    @Test
    void remove_ShouldThrowExceptionIfQuestionNotAvailable() {
        String question = "Вопрос";
        String answer = "Ответ";

        assertThrows(RuntimeException.class, () -> javaQuestionService.remove(question, answer));
    }

    @Test
    void getAll_ShouldReturnAllQuestionsAvailable() {
        String question = "Вопрос";
        String answer = "Ответ";
        String questionTwo = "Вопрос 2";
        String answerTwo = "Ответ 2";

        javaQuestionService.add(question, answer);
        javaQuestionService.add(questionTwo, answerTwo);

        Collection<Question> result = javaQuestionService.getAll();

        assertEquals(2, result.size());
        assertTrue(result.contains(new Question(question, answer)));
        assertTrue(result.contains(new Question(questionTwo, answerTwo)));
    }

    @Test
    void getRandomQuestion_ShouldReturnAnyRandomQuestionIfQuestionsAvailable() {
        Question firstQuestion = new Question("Java вопрос 2", "Java ответ 2");
        Question secondQuestion = new Question("Java вопрос 3", "Java ответ 3");
        Question thirdQuestion = new Question("Java вопрос 4", "Java ответ 4");

        javaQuestionService.add(firstQuestion.getQuestion(), firstQuestion.getAnswer());
        javaQuestionService.add(secondQuestion.getQuestion(), secondQuestion.getAnswer());
        javaQuestionService.add(thirdQuestion.getQuestion(), thirdQuestion.getAnswer());

        Question randomResult = javaQuestionService.getRandomQuestion();

        assertNotNull(randomResult);
        assertTrue(javaQuestionService.getAll().contains(randomResult));
    }

    @Test
    void getRandomQuestion_ShouldReturnExceptionIfQuestionsNotAvailable() {
        assertThrows(RuntimeException.class, () -> javaQuestionService.getRandomQuestion());
    }
}