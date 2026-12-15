package org.example.projectm5.model.dto.response;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

    private int status;
    private String message;
    private  T data;
    private LocalDateTime timestamp;

    //tao phuong thuc dung chung cho nhieu controller
    //static goi = ten class khong can tao doi tuong
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .status(200)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Tạo mới thành công
    public static <T> ApiResponse<T> created(String message, T data) {
        return ApiResponse.<T>builder()
                .status(201)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }
    // Thất bại
    public static <T> ApiResponse<T> error(int status, String message) {
        return ApiResponse.<T>builder()
                .status(status)
                .message(message)
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }
//validate du lieu
public static <T> ApiResponse<T> validationError(String message, T errors) {

    return ApiResponse.<T>builder()
            .status(400)
            .message(message)
            .data(errors)
            .timestamp(LocalDateTime.now())
            .build();
}

}
