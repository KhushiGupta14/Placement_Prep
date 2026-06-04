package com.placementprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.placementprep.model.Attempt;

public interface AttemptRepository extends JpaRepository<Attempt, Long> {
}