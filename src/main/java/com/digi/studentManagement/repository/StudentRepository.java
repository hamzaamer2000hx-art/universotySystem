package com.digi.studentManagement.repository;


import com.digi.studentManagement.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

    boolean existsByEmail(String email);


}
