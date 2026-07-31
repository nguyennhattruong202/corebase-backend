package com.truong.corebase.service.implement;

import com.truong.corebase.dto.response.CourseClassResponse;
import com.truong.corebase.enums.ClassStatus;
import com.truong.corebase.repository.CourseClassRepository;
import com.truong.corebase.service.CourseClassService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class CourseClassServiceImpl implements CourseClassService {
    private final CourseClassRepository courseClassRepository;

    @Override
    public Page<CourseClassResponse> getClasses(ClassStatus status, UUID campusId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return courseClassRepository.findAllWithFilters(status, campusId, pageable)
                .map(CourseClassResponse::from);
    }
}
