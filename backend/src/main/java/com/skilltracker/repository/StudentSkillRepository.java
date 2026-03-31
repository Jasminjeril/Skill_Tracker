package com.skilltracker.repository;

import com.skilltracker.model.StudentSkill;
import com.skilltracker.model.User;
import com.skilltracker.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentSkillRepository extends JpaRepository<StudentSkill, Long> {
    List<StudentSkill> findByUser(User user);
    Optional<StudentSkill> findByUserAndSkill(User user, Skill skill);
}
