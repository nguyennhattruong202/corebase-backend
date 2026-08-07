package com.truong.corebase.service;

import com.truong.corebase.dto.response.CourseClassResponse;
import com.truong.corebase.entity.Campus;
import com.truong.corebase.entity.CourseClass;
import com.truong.corebase.entity.Teacher;
import com.truong.corebase.enums.ClassMethod;
import com.truong.corebase.enums.ClassStatus;
import com.truong.corebase.enums.ClassType;
import com.truong.corebase.enums.Gender;
import com.truong.corebase.repository.CourseClassRepository;
import com.truong.corebase.service.implement.CourseClassServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CourseClassServiceImplTest {
    @Mock
    private CourseClassRepository courseClassRepository;
    @InjectMocks
    private CourseClassServiceImpl courseClassServiceImpl;

    @Test
    @DisplayName("getClasses: trả về page đúng format khi có dữ liệu")
    void getClasses_shouldReturnMappedPage() {
        // Arrange
        CourseClass mockCourseClass = buildMockCourseClass();
        Page<CourseClass> mockPage = new PageImpl<>(List.of(mockCourseClass));
        when(courseClassRepository.findAllWithFilters(any(), any(), any(Pageable.class)))
                .thenReturn(mockPage);

        // Act
        Page<CourseClassResponse> result = courseClassServiceImpl.getClasses(
                null, null, 0, 20);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalElements()).isEqualTo(1);
        assertThat(result.getNumber()).isZero();
        assertThat(result.getTotalPages()).isEqualTo(1);

        CourseClassResponse firstItem = result.getContent().getFirst();

        assertThat(firstItem.name()).isEqualTo("PVT-Trial-Offline");
        assertThat(firstItem.status()).isEqualTo("ACTIVE");

        verify(courseClassRepository).findAllWithFilters(any(), any(), any(Pageable.class));
        verifyNoMoreInteractions(courseClassRepository);
    }

    @Test
    @DisplayName("getClasses: trả về page rỗng khi không có lớp nào")
    void getClasses_shouldReturnEmptyPage_whenNoClasses() {
        when(courseClassRepository.findAllWithFilters(any(), any(), any(Pageable.class)))
                .thenReturn(Page.empty());

        Page<CourseClassResponse> result = courseClassServiceImpl.getClasses(
                null, null, 0, 20);

        assertThat(result).isNotNull();
        assertThat(result.getContent()).isEmpty();
        assertThat(result.getTotalElements()).isZero();

        verify(courseClassRepository).findAllWithFilters(any(), any(), any(Pageable.class));
        verifyNoMoreInteractions(courseClassRepository);
    }

    private CourseClass buildMockCourseClass() {
        Campus campus = new Campus();
        campus.setId(UUID.randomUUID());
        campus.setCode("PVT");
        campus.setName("Phan Văn Trị");

        Teacher teacher = new Teacher();
        teacher.setId(UUID.randomUUID());
        teacher.setFullName("Nguyễn Văn A");
        teacher.setGender(Gender.MALE);
        teacher.setEmail("nguyenvana@gmail.com");

        CourseClass courseClass = new CourseClass();
        courseClass.setId(UUID.randomUUID());
        courseClass.setName("PVT-Trial-Offline");
        courseClass.setType(ClassType.TRIAL);
        courseClass.setMethod(ClassMethod.OFFLINE);
        courseClass.setStatus(ClassStatus.ACTIVE);
        courseClass.setCampus(campus);
        courseClass.setTeacher(teacher);
        courseClass.setStartedAt(LocalDate.of(2026, 7, 26));

        return courseClass;
    }
}
