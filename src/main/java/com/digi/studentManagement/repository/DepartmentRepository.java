package com.digi.studentManagement.repository;

import com.digi.studentManagement.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity , Long> {

}
