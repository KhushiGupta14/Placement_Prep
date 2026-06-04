package com.placementprep.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.placementprep.dto.TopicRequestDTO;
import com.placementprep.dto.TopicResponseDTO;
import com.placementprep.model.Topic;
import com.placementprep.repository.TopicRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TopicService {

    private final TopicRepository topicRepository;

    public TopicResponseDTO addTopic(TopicRequestDTO request) {

        String name = request.getName().trim().toLowerCase();

        if (topicRepository.findByName(name).isPresent()) {
            throw new RuntimeException("Topic already exists");
        }

        Topic topic = Topic.builder()
                .name(name)
                .build();

        Topic saved = topicRepository.save(topic);

        return TopicResponseDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .build();
    }
    
    public List<TopicResponseDTO> getAllTopics() {
        return topicRepository.findAll()
                .stream()
                .map(t -> TopicResponseDTO.builder()
                        .id(t.getId())
                        .name(t.getName())
                        .build())
                .toList();
    }
}