package com.placementprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.placementprep.model.MockTest;

public interface MockTestRepository extends JpaRepository<MockTest, Long> {
}