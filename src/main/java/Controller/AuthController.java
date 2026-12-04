package Controller;

import Model.Dto.Request.LoginRequest;
import Model.Dto.Request.RegisterRequest;
import Model.Dto.Resonse.ApiResponse;
import Model.Dto.Resonse.LoginResponse;
import Model.Dto.Resonse.RegisterResponse;
import Model.Entity.User;
import Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api.myservice.com/v1/auth")

public class AuthController {
    private final UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<ApiResponse<RegisterResponse>> register(@Valid @RequestBody RegisterRequest registerRequest){
        User user = userService.registerUser(registerRequest);
        RegisterResponse registerResponse = RegisterResponse.builder()
                .id(user.getUserId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullname())
                .avatar(user.getAvatar())
                .address(user.getAddress())
                .phone(user.getPhone())
                .build();
        ApiResponse<RegisterResponse> response = ApiResponse.<RegisterResponse>builder()
                .status(201)
                .message("Dang ky thanh cong")
                .data(registerResponse)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PostMapping("/sign-in")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse = userService.login(loginRequest);
        ApiResponse<LoginResponse> response = ApiResponse.<LoginResponse>builder()
                .status(200)
                .message("Dang nhap thanh cong")
                .data(loginResponse)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
