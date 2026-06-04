package com.placementprep.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.placementprep.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
	
	@Query(value = "SELECT * FROM question ORDER BY RAND() LIMIT 5", nativeQuery = true)
	List<Question> getRandomQuestions();
}