package com.edtech.platform.service;

import com.edtech.platform.dto.QuizDTO;
import com.edtech.platform.dto.QuestionDTO;
import com.edtech.platform.entity.Quiz;
import com.edtech.platform.entity.Module;
import com.edtech.platform.entity.Question;
import com.edtech.platform.exception.ResourceNotFoundException;
import com.edtech.platform.repository.QuizRepository;
import com.edtech.platform.repository.ModuleRepository;
import com.edtech.platform.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {
    
    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public QuizDTO createQuiz(Long moduleId, QuizDTO quizDTO) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        Quiz quiz = Quiz.builder()
                .title(quizDTO.getTitle())
                .description(quizDTO.getDescription())
                .module(module)
                .totalQuestions(quizDTO.getTotalQuestions())
                .passingScore(quizDTO.getPassingScore())
                .isActive(true)
                .build();

        return convertToDTO(quizRepository.save(quiz));
    }

    public QuizDTO getQuizById(Long quizId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
        return convertToDTO(quiz);
    }

    public List<QuizDTO> getModuleQuizzes(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        return quizRepository.findByModule(module)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void addQuestion(Long quizId, QuestionDTO questionDTO) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));

        Question question = Question.builder()
                .quiz(quiz)
                .questionText(questionDTO.getQuestionText())
                .optionA(questionDTO.getOptionA())
                .optionB(questionDTO.getOptionB())
                .optionC(questionDTO.getOptionC())
                .optionD(questionDTO.getOptionD())
                .correctAnswer(questionDTO.getCorrectAnswer())
                .explanation(questionDTO.getExplanation())
                .sequenceNumber(questionDTO.getSequenceNumber())
                .build();

        questionRepository.save(question);
    }

    public QuizDTO updateQuiz(Long quizId, QuizDTO quizDTO) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));

        if (quizDTO.getTitle() != null) {
            quiz.setTitle(quizDTO.getTitle());
        }
        if (quizDTO.getDescription() != null) {
            quiz.setDescription(quizDTO.getDescription());
        }
        if (quizDTO.getPassingScore() != null) {
            quiz.setPassingScore(quizDTO.getPassingScore());
        }
        if (quizDTO.getIsActive() != null) {
            quiz.setIsActive(quizDTO.getIsActive());
        }

        quizRepository.save(quiz);
        return convertToDTO(quiz);
    }

    public void deleteQuiz(Long quizId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
        quizRepository.delete(quiz);
    }

    private QuizDTO convertToDTO(Quiz quiz) {
        List<QuestionDTO> questions = questionRepository.findByQuizOrderBySequenceNumber(quiz)
                .stream()
                .map(this::questionToDTO)
                .collect(Collectors.toList());

        return QuizDTO.builder()
                .id(quiz.getId())
                .title(quiz.getTitle())
                .description(quiz.getDescription())
                .totalQuestions(quiz.getTotalQuestions())
                .passingScore(quiz.getPassingScore())
                .isActive(quiz.getIsActive())
                .questions(questions)
                .build();
    }

    private QuestionDTO questionToDTO(Question question) {
        return QuestionDTO.builder()
                .id(question.getId())
                .questionText(question.getQuestionText())
                .optionA(question.getOptionA())
                .optionB(question.getOptionB())
                .optionC(question.getOptionC())
                .optionD(question.getOptionD())
                .correctAnswer(question.getCorrectAnswer())
                .explanation(question.getExplanation())
                .sequenceNumber(question.getSequenceNumber())
                .build();
    }
}
