package com.placementprep.service;

import org.springframework.stereotype.Service;

import com.placementprep.dto.MockTestRequestDTO;
import com.placementprep.dto.MockTestResponseDTO;
import com.placementprep.model.MockTest;
import com.placementprep.model.User;
import com.placementprep.repository.MockTestRepository;
import com.placementprep.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MockTestService {

    private final MockTestRepository mockTestRepository;
    private final UserRepository userRepository;

    public MockTestResponseDTO submitTest(MockTestRequestDTO request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        int total = request.getAnswers().size();

        long correct = request.getAnswers().values()
                .stream()
                .filter(v -> v)
                .count();

        double score = (correct * 100.0) / total;

        MockTest test = MockTest.builder()
                .user(user)
                .score((int) score)
                .totalQuestions(total)
                .build();

        mockTestRepository.save(test);

        return MockTestResponseDTO.builder()
                .totalQuestions(total)
                .correctAnswers((int) correct)
                .score(score)
                .build();
    }
}