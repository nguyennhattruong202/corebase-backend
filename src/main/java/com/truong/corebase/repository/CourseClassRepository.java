package com.truong.corebase.repository;

import com.truong.corebase.entity.CourseClass;
import com.truong.corebase.enums.ClassStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface CourseClassRepository extends JpaRepository<CourseClass, UUID> {
    @Query("""
            SELECT c FROM CourseClass c
            JOIN FETCH c.campus
            LEFT JOIN FETCH c.teacher
            WHERE (:status IS NULL OR c.status = :status)
              AND (:campusId IS NULL OR c.campus.id = :campusId)
            ORDER BY c.startedAt DESC
            """)
    Page<CourseClass> findAllWithFilters(@Param("status") ClassStatus status,
                                         @Param("campusId") UUID campusId,
                                         Pageable pageable);
}
