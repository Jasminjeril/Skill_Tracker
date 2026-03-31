package com.skilltracker.repository;

import com.skilltracker.model.TestResult;
import com.skilltracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    
    @Query("SELECT tr FROM TestResult tr JOIN FETCH tr.test t JOIN FETCH t.skill WHERE tr.user = :user")
    List<TestResult> findByUserWithTestAndSkill(@Param("user") User user);
    
    List<TestResult> findByUser(User user);
}
