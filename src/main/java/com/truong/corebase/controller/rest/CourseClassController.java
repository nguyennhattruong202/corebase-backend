package com.truong.corebase.controller.rest;

import com.truong.corebase.dto.response.CourseClassResponse;
import com.truong.corebase.dto.response.CustomApiResponse;
import com.truong.corebase.enums.ClassStatus;
import com.truong.corebase.service.CourseClassService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/classes")
@RequiredArgsConstructor
@Tag(name = "Classes", description = "Quản lý lớp học")
public class CourseClassController {
    private final CourseClassService courseClassService;

    @GetMapping
    @Operation(
            summary = "Lấy danh sách lớp học",
            description = "Hỗ trợ filter theo status và campus, phân trang"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Thành công"),
            @ApiResponse(responseCode = "401", description = "Chưa xác thực")
    })
    public ResponseEntity<CustomApiResponse<Page<CourseClassResponse>>> getClasses(
            @RequestParam(required = false) ClassStatus status,
            @RequestParam(required = false) UUID campusId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Page<CourseClassResponse> data = courseClassService.getClasses(status, campusId, page, size);
        return ResponseEntity.ok(CustomApiResponse.success(data));
    }
}
