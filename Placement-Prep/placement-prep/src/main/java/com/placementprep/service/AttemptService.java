package com.placementprep.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.placementprep.dto.AttemptRequestDTO;
import com.placementprep.dto.AttemptResponseDTO;
import com.placementprep.dto.DashboardResponseDTO;
import com.placementprep.model.Attempt;
import com.placementprep.model.Question;
import com.placementprep.model.User;
import com.placementprep.repository.AttemptRepository;
import com.placementprep.repository.QuestionRepository;
import com.placementprep.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttemptService {

    private final AttemptRepository attemptRepository;
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;

    public AttemptResponseDTO addAttempt(AttemptRequestDTO request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        Attempt attempt = Attempt.builder()
                .user(user)
                .question(question)
                .isCorrect(request.getIsCorrect())
                .attemptedAt(LocalDateTime.now())
                .build();

        Attempt saved = attemptRepository.save(attempt);

        return AttemptResponseDTO.builder()
                .id(saved.getId())
                .userName(saved.getUser().getName())
                .questionTitle(saved.getQuestion().getTitle())
                .topicName(saved.getQuestion().getTopic().getName())
                .isCorrect(saved.isCorrect())
                .attemptedAt(saved.getAttemptedAt())
                .build();
    }
    
    public DashboardResponseDTO getDashboard(Long userId) {

        List<Attempt> attempts = attemptRepository.findAll()
                .stream()
                .filter(a -> a.getUser().getId().equals(userId))
                .toList();

        if (attempts.isEmpty()) {
            return DashboardResponseDTO.builder()
                    .totalAttempts(0)
                    .accuracy(0)
                    .weakestTopic("N/A")
                    .build();
        }

        int total = attempts.size();

        long correct = attempts.stream()
                .filter(Attempt::isCorrect)
                .count();

        double accuracy = (correct * 100.0) / total;

        // 🔥 Topic-wise grouping
        Map<String, List<Attempt>> topicMap = attempts.stream()
                .collect(Collectors.groupingBy(
                        a -> a.getQuestion().getTopic().getName()
                ));

        String weakestTopic = null;
        double minAccuracy = 101;

        for (String topic : topicMap.keySet()) {
            List<Attempt> topicAttempts = topicMap.get(topic);

            long topicCorrect = topicAttempts.stream()
                    .filter(Attempt::isCorrect)
                    .count();

            double topicAccuracy = (topicCorrect * 100.0) / topicAttempts.size();

            if (topicAccuracy < minAccuracy) {
                minAccuracy = topicAccuracy;
                weakestTopic = topic;
            }
        }

        return DashboardResponseDTO.builder()
                .totalAttempts(total)
                .accuracy(accuracy)
                .weakestTopic(weakestTopic)
                .build();
    }
    
   
}