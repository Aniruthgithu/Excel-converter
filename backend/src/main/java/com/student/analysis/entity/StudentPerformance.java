package com.student.analysis.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "student_performance")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentPerformance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Integer age;

    @Column(name = "class_name")
    private String className;

    @Column(name = "school_name")
    private String schoolName;

    private String stream;

    private String category;

    @Column(name = "study_habit")
    private String studyHabit;

    private String duration;

    private String hobbies; // Saved as comma-separated values

    @Column(name = "sleeping_time")
    private String sleepingTime;

    @Column(name = "regular_activity")
    private String regularActivity;

    @Column(name = "quarterly_mark")
    private String quarterlyMark;

    @Column(name = "half_yearly_mark")
    private String halfYearlyMark;

    @Column(name = "board_mark")
    private String boardMark;

    @Column(name = "writing_practice")
    private String writingPractice;

    @Column(name = "sample_paper")
    private String samplePaper;

    @Column(name = "mode_of_study")
    private String modeOfStudy;

    @Column(name = "attendance")
    private String attendance;

    @Column(name = "coaching_at_school")
    private String coachingAtSchool;

    @Column(name = "parents_involvement")
    private String parentsInvolvement;

    @Column(name = "travel_time")
    private String travelTime;

    @Column(columnDefinition = "TEXT")
    private String suggestions;

    @Column(name = "image_path")
    private String imagePath;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
