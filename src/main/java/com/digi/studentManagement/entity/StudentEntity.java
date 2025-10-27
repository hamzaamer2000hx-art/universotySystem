package com.digi.studentManagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Table(name = "student")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private int enrollmentYear;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id")
    private DepartmentEntity department;

    @ManyToMany
    @JoinTable(
            name = "student_class_session", // name of the join table
            joinColumns = @JoinColumn(name = "STUDENT_ID"), // column that refers to Student id
            inverseJoinColumns = @JoinColumn(name = "class_id") // column that refers to ClassSession id
    )
    private List<ClassSessionEntity> classSessions;

}
