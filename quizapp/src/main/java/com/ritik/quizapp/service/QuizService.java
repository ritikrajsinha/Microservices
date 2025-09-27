package com.ritik.quizapp.service;

import com.ritik.quizapp.Dto.QuestionDto;
import com.ritik.quizapp.dao.QuestionRepo;
import com.ritik.quizapp.dao.QuizRepo;
import com.ritik.quizapp.model.Question;
import com.ritik.quizapp.model.Quiz;
import com.ritik.quizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class QuizService {

    @Autowired
    QuestionRepo questionRepo;

    @Autowired
    QuizRepo quizRepo;





    public void createQuiz(String category, int numQ, String title) {


        List<Question> list=questionRepo.getRandomQuestionByCategory(category,numQ);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(list);
         quizRepo.save(quiz);





    }

    public List<QuestionDto> getQuestionsForQuiz(Integer id) {

        Quiz quiz=quizRepo.findById(id).orElse(new Quiz());
        List<Question> questionsFromDb=quiz.getQuestions();
        List<QuestionDto> questionForusers=new ArrayList<>();

        for(int i=0;i<questionsFromDb.size();i++)
        {
            QuestionDto qw=new QuestionDto(questionsFromDb.get(i).getId(),questionsFromDb.get(i).getQuestionTitle(),questionsFromDb.get(i).getOption1(),questionsFromDb.get(i).getOption2(),questionsFromDb.get(i).getOption3(),questionsFromDb.get(i).getOption4());
            questionForusers.add(qw);
        }
        return questionForusers;
    }

    public Integer calculateScore(Integer id, List<Response> responses) {
        Quiz quiz = quizRepo.findById(id).get();
        List<Question> questions = quiz.getQuestions();
        int right = 0;
        int i = 0;
        for(Response response : responses){
            if(response.getResponse().equals(questions.get(i).getRightAnswer()) && response.getResponse()!=null && questions.get(i).getRightAnswer()!=null)
                right++;

            i++;
        }
        return right;
    }
}
