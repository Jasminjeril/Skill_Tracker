package com.skilltracker.repository;

import com.skilltracker.model.PlacementPrediction;
import com.skilltracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlacementPredictionRepository extends JpaRepository<PlacementPrediction, Long> {
    Optional<PlacementPrediction> findByUser(User user);
}
