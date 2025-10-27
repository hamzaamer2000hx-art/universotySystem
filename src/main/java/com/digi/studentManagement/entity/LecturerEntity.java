package com.digi.studentManagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "lecturer")
@AllArgsConstructor
@NoArgsConstructor
public class LecturerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lecturer_id")
    private  Long id;
    private  String name;


    @ManyToOne
    @JoinColumn(name = "department_id")
    private DepartmentEntity department;

    @ManyToMany(mappedBy = "lecturer")
    private List<CourseEntity> courseEntities;

    @OneToMany(mappedBy = "lecturer")
    private List<ClassSessionEntity> classSessionEntities;
}
