package projectM5.controller;

import projectM5.model.dto.request.LoginRequest;
import projectM5.model.dto.request.RegisterRequest;
import projectM5.model.dto.response.ApiResponse;
import projectM5.model.dto.response.LoginResponse;
import projectM5.model.dto.response.RegisterResponse;
import projectM5.model.entity.User;
import projectM5.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    //dang ky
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

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Dang ky thanh cong",registerResponse));

    }
//dang nhap
    @PostMapping("/sign-in")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse = userService.login(loginRequest);

        return ResponseEntity.ok(ApiResponse.success("Dang nhap thanh cong",loginResponse));
    }

}
