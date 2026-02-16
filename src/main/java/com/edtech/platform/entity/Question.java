package com.edtech.platform.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String questionText;

    @Column(columnDefinition = "LONGTEXT")
    private String optionA;

    @Column(columnDefinition = "LONGTEXT")
    private String optionB;

    @Column(columnDefinition = "LONGTEXT")
    private String optionC;

    @Column(columnDefinition = "LONGTEXT")
    private String optionD;

    @Column(length = 1, nullable = false)
    private String correctAnswer;

    @Column(columnDefinition = "LONGTEXT")
    private String explanation;

    @Column(nullable = false)
    private Integer sequenceNumber;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
