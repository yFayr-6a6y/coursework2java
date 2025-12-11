package com.example.coursework2.service;

import com.example.coursework2.model.Question;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class ExaminerServiceImplTest {

    private final QuestionService questionService = Mockito.mock(QuestionService.class);
    private final ExaminerServiceImpl examinerService = new ExaminerServiceImpl(questionService);

    @Test
    void getQuestionsLessThanAvailable() {
        when(questionService.getAll())
                .thenReturn(Set.of(
                        new Question("q1", "a1"),
                        new Question("q2", "a2"),
                        new Question("q3", "a3")
                ));

        List<Question> result = examinerService.getQuestions(2);
        assertEquals(2, result.size());
        assertTrue(result.stream().containsAll(result));
    }

    @Test
    void getQuestionsMoreThanAvailableThrows() {
        when(questionService.getAll()).thenReturn(Set.of(new Question("q", "a")));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> examinerService.getQuestions(5));
        assertTrue(ex.getMessage().contains("Запрошено 5"));
    }

    @Test
    void returnedQuestionsAreUnique() {
        when(questionService.getAll())
                .thenReturn(Set.of(
                        new Question("1", "1"),
                        new Question("2", "2"),
                        new Question("3", "3"),
                        new Question("4", "4")
                ));

        List<Question> result = examinerService.getQuestions(4);
        assertEquals(4, result.size());
        assertEquals(4, Set.copyOf(result).size());
    }
}