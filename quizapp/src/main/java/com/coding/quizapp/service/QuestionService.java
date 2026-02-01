package com.coding.quizapp.service;

import com.coding.quizapp.entity.Question;
import com.coding.quizapp.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository questionRepository;

    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        return ResponseEntity.ok(questions);
    }

    public ResponseEntity <List<Question>>getQuestionsByCategory(String category) {
        List<Question> questions = questionRepository.findByCategory(category);
        return ResponseEntity.ok(questions);
    }

    public ResponseEntity <String> addQuestion(Question question) {
        questionRepository.save(question);
        return new ResponseEntity<>( "Question added successfully",  HttpStatus.CREATED);
    }
}
