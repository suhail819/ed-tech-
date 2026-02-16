package com.edtech.platform.service;

import com.edtech.platform.entity.QuizAttempt;
import com.edtech.platform.entity.Quiz;
import com.edtech.platform.entity.User;
import com.edtech.platform.entity.Question;
import com.edtech.platform.exception.ResourceNotFoundException;
import com.edtech.platform.repository.QuizAttemptRepository;
import com.edtech.platform.repository.QuizRepository;
import com.edtech.platform.repository.UserRepository;
import com.edtech.platform.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class QuizAttemptService {
    
    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public QuizAttempt submitQuizAttempt(Long studentId, Long quizId, Map<String, String> answers, Integer durationSeconds) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));

        List<Question> questions = questionRepository.findByQuizOrderBySequenceNumber(quiz);

        int correctCount = 0;
        for (Question question : questions) {
            String studentAnswer = answers.get("q" + question.getId());
            if (studentAnswer != null && studentAnswer.equals(question.getCorrectAnswer())) {
                correctCount++;
            }
        }

        double score = (correctCount * 100.0) / questions.size();
        boolean isPassed = score >= quiz.getPassingScore();

        QuizAttempt attempt = QuizAttempt.builder()
                .student(student)
                .quiz(quiz)
                .score(score)
                .totalQuestions(questions.size())
                .correctAnswers(correctCount)
                .isPassed(isPassed)
                .durationSeconds(durationSeconds)
                .answers(answers.toString())
                .build();

        return quizAttemptRepository.save(attempt);
    }

    public List<QuizAttempt> getStudentQuizAttempts(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return quizAttemptRepository.findByStudent(student);
    }

    public List<QuizAttempt> getQuizAttempts(Long quizId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
        return quizAttemptRepository.findByQuiz(quiz);
    }

    public QuizAttempt getAttemptDetails(Long attemptId) {
        return quizAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new ResourceNotFoundException("Attempt not found"));
    }
}
