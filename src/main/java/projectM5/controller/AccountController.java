package projectM5.controller;

import projectM5.model.dto.request.AccountUpdateRequest;
import projectM5.model.dto.request.ChangePassRequest;
import projectM5.model.dto.response.AccountResponse;
import projectM5.model.dto.response.ApiResponse;
import projectM5.security.UserPrincipal;
import projectM5.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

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
