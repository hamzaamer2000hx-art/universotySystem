package com.digi.studentManagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.List;

@Data
@Entity
@Table(name = "class_session")
@AllArgsConstructor
@NoArgsConstructor
public class ClassSessionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "class_id")
    private Long id;

    private LocalTime startTime;
    private LocalTime endTime;
    private String location;
    private int maxCapacity;


    @ManyToMany(mappedBy = "classSessions")
    private List<StudentEntity> enrolledStudents;

    @ManyToMany
    @JoinTable(
            name = "class_course_link",
            joinColumns = @JoinColumn(name = "class_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<CourseEntity> courses;

    @ManyToOne
    @JoinColumn(name = "lecturer_id")
    private LecturerEntity lecturer;


}
