package com.skilltracker.repository;

import com.skilltracker.model.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {
    @Query("SELECT t FROM Test t JOIN FETCH t.skill")
    List<Test> findAllWithSkills();
}
