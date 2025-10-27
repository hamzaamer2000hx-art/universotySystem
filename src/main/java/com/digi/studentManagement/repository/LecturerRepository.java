package com.digi.studentManagement.repository;

import com.digi.studentManagement.entity.LecturerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LecturerRepository extends JpaRepository<LecturerEntity,Long> {
}
