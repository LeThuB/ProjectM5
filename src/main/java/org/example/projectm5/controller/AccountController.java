package org.example.projectm5.controller;

import org.example.projectm5.model.dto.request.AccountUpdateRequest;
import org.example.projectm5.model.dto.request.ChangePassRequest;
import org.example.projectm5.model.dto.response.AccountResponse;
import org.example.projectm5.model.dto.response.ApiResponse;
import org.example.projectm5.security.UserPrincipal;
import org.example.projectm5.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api.myservice.com/v1/user/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    //xem thong tin
    @GetMapping
    public ResponseEntity<ApiResponse<AccountResponse>> getProfile(
            @AuthenticationPrincipal UserPrincipal userPrincipal
    ) {
        Long userId = userPrincipal.getId();

        AccountResponse accountResponse = accountService.getProfile(userId);

        return  ResponseEntity.ok(ApiResponse.success("Thong tin nguoi dung",accountResponse));
    }

    //cap nhat
    @PutMapping
    public ResponseEntity<ApiResponse<AccountResponse>> updateProfile(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @Valid @RequestBody AccountUpdateRequest request) {

        AccountResponse accountResponse = accountService.updateProfile(userPrincipal.getId(), request);

        return ResponseEntity.ok(ApiResponse.success("Cap nhat thong tin thanh cong",accountResponse));

    }

    //thay doi mat khau
    @PutMapping("/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @Valid @RequestBody ChangePassRequest request) {

        accountService.changePassword(userPrincipal.getId(), request);

        return ResponseEntity.ok(ApiResponse.success("Đổi mật khẩu thành công",null));
    }
}
