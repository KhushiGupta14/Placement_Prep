package com.placementprep.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.placementprep.model.Topic;

public interface TopicRepository extends JpaRepository<Topic, Long> {
    Optional<Topic> findByName(String name);
}