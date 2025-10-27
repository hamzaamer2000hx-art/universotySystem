package com.digi.studentManagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "department")
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long id;


    private  String name;


    @OneToMany(mappedBy = "department" )
    private List<StudentEntity> students = new ArrayList<>();

    @OneToMany(mappedBy = "department" )
    private List<LecturerEntity> lecturerEntities = new ArrayList<>();

    @OneToMany(mappedBy = "department" )
    private List<CourseEntity> courseEntities = new ArrayList<>();
}
