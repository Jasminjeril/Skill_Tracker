package com.skilltracker.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_learning_paths", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "learning_path_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentLearningPath {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "learning_path_id", nullable = false)
    private LearningPath learningPath;

    private Integer progress; // percentage 0-100
}
