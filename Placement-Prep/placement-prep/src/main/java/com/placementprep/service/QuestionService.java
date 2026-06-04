package com.placementprep.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.placementprep.dto.QuestionRequestDTO;
import com.placementprep.dto.QuestionResponseDTO;
import com.placementprep.model.Question;
import com.placementprep.model.Topic;
import com.placementprep.repository.QuestionRepository;
import com.placementprep.repository.TopicRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final TopicRepository topicRepository;

    public QuestionResponseDTO addQuestion(QuestionRequestDTO request) {

        Topic topic = topicRepository.findById(request.getTopicId())
                .orElseThrow(() -> new RuntimeException("Topic not found"));

        Question question = Question.builder()
                .title(request.getTitle().trim())
                .topic(topic)
                .build();

        Question saved = questionRepository.save(question);

        return QuestionResponseDTO.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .topicName(saved.getTopic().getName())
                .build();
    }

    public List<QuestionResponseDTO> getAllQuestions() {
        return questionRepository.findAll()
                .stream()
                .map(q -> QuestionResponseDTO.builder()
                        .id(q.getId())
                        .title(q.getTitle())
                        .topicName(q.getTopic().getName())
                        .build())
                .toList();
    }
}