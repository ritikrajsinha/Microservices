package com.ritik.quizapp.service;

import com.ritik.quizapp.Dto.QuestionDto;
import com.ritik.quizapp.dao.QuestionRepo;
import com.ritik.quizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;



    public List<Question> geAllQuestions()
    {
        return questionRepo.findAll();

    };

    public List<Question> findByCategory(String category) {
        return questionRepo.findByCategoryIgnoreCase(category);
    }

    public Question addQuestion(Question question) {
        return questionRepo.save(question);
    }
}
