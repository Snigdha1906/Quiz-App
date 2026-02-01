package com.coding.quizapp.service;

import com.coding.quizapp.entity.Question;
import com.coding.quizapp.entity.QuestionWrapper;
import com.coding.quizapp.entity.Quiz;
import com.coding.quizapp.entity.Response;
import com.coding.quizapp.repository.QuestionRepository;
import com.coding.quizapp.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepository;
    @Autowired
    QuestionRepository questionRepository;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Question> questions = questionRepository.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizRepository.save(quiz);

        return new ResponseEntity<>("Quiz created successfully", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
       Optional<Quiz> quiz =  quizRepository.findById(id);
       List<Question> questionsFromDB = quiz.get().getQuestions();
       List<QuestionWrapper> questionWForUser = new ArrayList<>();
       for (Question q : questionsFromDB) {
           QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
           questionWForUser.add(qw);
       }
       return new ResponseEntity<>(questionWForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Quiz quiz = quizRepository.findById(id).get();
        List<Question> questions = quiz.getQuestions();
        int correctAnswer = 0;
        int i = 0;
        for(Response response : responses) {
            if (response.getResponse().equals(questions.get(i).getRightAnswer()))
                correctAnswer++;

            i++;
        }
        return new ResponseEntity<>(correctAnswer, HttpStatus.OK);
    }
}
