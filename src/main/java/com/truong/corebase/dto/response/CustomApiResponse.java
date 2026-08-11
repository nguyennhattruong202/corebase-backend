package com.truong.corebase.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomApiResponse<T> {
    // Mã code logic (dùng HTTP Status Code hoặc Custom Business Code)
    private int code;

    // Message thông báo
    private String message;

    // Dữ liệu payload thực tế
    private T data;

    // Dấu vết thời gian
    @Builder.Default
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp = LocalDateTime.now();

    /**
     * Trường hợp thành công, nhưng không trả về data
     */
    public static <T> CustomApiResponse<T> success() {
        return CustomApiResponse.<T>builder()
                .code(HttpStatus.OK.value())
                .message("Success")
                .build();
    }

    /**
     * Trường hợp thành công, có trả về data
     */
    public static <T> CustomApiResponse<T> success(T data) {
        return CustomApiResponse.<T>builder()
                .code(HttpStatus.OK.value())
                .message("Success")
                .data(data)
                .build();
    }

    /**
     * Trường hợp thành công, có data và tùy chỉnh message
     */
    public static <T> CustomApiResponse<T> success(String message, T data) {
        return CustomApiResponse.<T>builder()
                .code(HttpStatus.OK.value())
                .message(message)
                .data(data)
                .build();
    }

    /**
     * Trường hợp Error có kiểm soát (Truyền code lỗi và tin nhắn)
     */
    public static <T> CustomApiResponse<T> error(int code, String message) {
        return CustomApiResponse.<T>builder()
                .code(code)
                .message(message)
                .build();
    }

    /**
     * Trường hợp Server Error (Default 500)
     */
    public static <T> CustomApiResponse<T> error(String message) {
        return CustomApiResponse.<T>builder()
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(message)
                .build();
    }
}
