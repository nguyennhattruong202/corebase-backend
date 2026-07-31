package com.truong.corebase.service;

import com.truong.corebase.dto.response.CourseClassResponse;
import com.truong.corebase.enums.ClassStatus;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface CourseClassService {
    Page<CourseClassResponse> getClasses(ClassStatus status, UUID campusId, int page, int size);
}
