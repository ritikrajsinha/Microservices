package com.ritik.quizapp.controller;

import com.ritik.quizapp.Dto.QuestionDto;
import com.ritik.quizapp.model.Quiz;
import com.ritik.quizapp.model.Response;
import com.ritik.quizapp.service.QuestionService;
import com.ritik.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {


    @Autowired
    QuizService quizService;


    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title )
    {
        quizService.createQuiz(category, numQ, title);
        return ResponseEntity.ok("Success");

    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionDto>> getQuestionsforQuiz(@PathVariable Integer id)
    {
        return new ResponseEntity<>(quizService.getQuestionsForQuiz(id), HttpStatus.OK);
    }
    @PostMapping("Submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses)
    {
        return new ResponseEntity<>(quizService.calculateScore(id,responses), HttpStatus.OK);
    }
}
