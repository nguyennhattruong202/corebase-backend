package com.truong.corebase.dto.response;

import com.truong.corebase.entity.CourseClass;

import java.time.LocalDate;
import java.util.UUID;

public record CourseClassResponse(UUID id,
                                  String name,
                                  String type,
                                  String campus,
                                  String teacher,
                                  String method,
                                  String status,
                                  LocalDate startedAt,
                                  LocalDate endedAt,
                                  String note) {
    public static CourseClassResponse from(CourseClass c) {
        return new CourseClassResponse(
                c.getId(),
                c.getName(),
                c.getType().getDisplayName(),
                c.getCampus().getDisplayName(),
                c.getTeacher() != null ? c.getTeacher().getFullName() : null,
                c.getMethod().name(),
                c.getStatus().name(),
                c.getStartedAt(),
                c.getEndedAt(),
                c.getNote()
        );
    }
}
