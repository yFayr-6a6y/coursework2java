package com.example.coursework2.service;

import com.example.coursework2.model.Question;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;
    private final Random random = new Random();

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public List<Question> getQuestions(int amount) {
        Set<Question> source = new HashSet<>(questionService.getAll());

        if (amount > source.size()) {
            throw new IllegalArgumentException(
                    "Запрошено %d вопросов, но доступно только %d".formatted(amount, source.size())
            );
        }

        List<Question> result = new ArrayList<>();
        List<Question> temp = new ArrayList<>(source);

        for (int i = 0; i < amount; i++) {
            int index = random.nextInt(temp.size());
            result.add(temp.remove(index));
        }
        return result;
    }
}