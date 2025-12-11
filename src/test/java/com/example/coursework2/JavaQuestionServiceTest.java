package com.example.coursework2.service;

import com.example.coursework2.exception.QuestionAlreadyExistsException;
import com.example.coursework2.exception.QuestionNotFoundException;
import com.example.coursework2.model.Question;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private final JavaQuestionService service = new JavaQuestionService();

    @Test
    void addAndGetAll() {
        Question q = new Question("Q1", "A1");
        service.add(q);
        assertTrue(service.getAll().contains(q));
    }

    @Test
    void addDuplicateThrows() {
        Question q = new Question("Q", "A");
        service.add(q);
        assertThrows(QuestionAlreadyExistsException.class, () -> service.add(q));
    }

    @Test
    void removeExisting() {
        Question q = new Question("Q2", "A2");
        service.add(q);
        service.remove(q);
        assertFalse(service.getAll().contains(q));
    }

    @Test
    void removeNonExistingThrows() {
        assertThrows(QuestionNotFoundException.class,
                () -> service.remove(new Question("not", "exist")));
    }

    @Test
    void getRandomQuestion() {
        service.add("1", "1");
        service.add("2", "2");
        service.add("3", "3");

        Set<Question> obtained = new HashSet<>();
        for (int i = 0; i < 20; i++) {
            obtained.add(service.getRandomQuestion());
        }
        assertTrue(obtained.size() >= 2); // с высокой вероятностью будет больше одного
    }
}