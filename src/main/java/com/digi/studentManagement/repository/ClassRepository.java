package com.digi.studentManagement.repository;

import com.digi.studentManagement.entity.ClassSessionEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalTime;
import java.util.List;

public interface ClassRepository extends JpaRepository<ClassSessionEntity, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT cs from ClassSessionEntity cs " +
            "Where cs.location = :location " +
            "AND cs.startTime < :newEndTime " +
            "AND cs.endTime > :newStartTime ")
    List<ClassSessionEntity> findConflictingSessionsWithLock(
            String location,
            LocalTime newStartTime,
            LocalTime newEndTime

    );

}
