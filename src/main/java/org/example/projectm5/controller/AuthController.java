package org.example.projectm5.controller;

import org.example.projectm5.model.dto.request.LoginRequest;
import org.example.projectm5.model.dto.request.RegisterRequest;
import org.example.projectm5.model.dto.response.ApiResponse;
import org.example.projectm5.model.dto.response.LoginResponse;
import org.example.projectm5.model.dto.response.RegisterResponse;
import org.example.projectm5.model.entity.User;
import org.example.projectm5.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
