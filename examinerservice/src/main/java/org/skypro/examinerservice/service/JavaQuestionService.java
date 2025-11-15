package org.skypro.examinerservice.service;

import org.skypro.examinerservice.model.Question;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions;
    private final Random random = new Random();

    public JavaQuestionService() {
        this.questions = new HashSet<>();
    }

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question remove(String question, String answer) {

        Question removedQuestion = new Question(question, answer);
        if (!questions.contains(removedQuestion)) {
            throw new RuntimeException("Вопрос не найден.");
        }
        questions.remove(removedQuestion);
        return removedQuestion;
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableSet(questions);
    }

    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new RuntimeException("В списке пока нет вопросов.");
        }
        int randomQuestion = random.nextInt(questions.size());
        return new ArrayList<>(questions).get(randomQuestion);
    }
}
