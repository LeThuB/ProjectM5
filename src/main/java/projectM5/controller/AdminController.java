package projectM5.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import projectM5.model.dto.request.ProductRequest;
import projectM5.model.dto.response.AdminProductResponse;
import projectM5.model.dto.response.AdminUserResponse;
import projectM5.model.dto.response.ApiResponse;
import projectM5.model.dto.response.ProductResponse;
import projectM5.security.UserPrincipal;
import projectM5.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api.myservice.com/v1/admin")
@RequiredArgsConstructor

public class AdminController {
    private final AdminService adminService;

    //xem ds user
    @GetMapping("/users")
    public ResponseEntity<ApiResponse<Page<AdminUserResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            @RequestParam(defaultValue = "userId") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<AdminUserResponse> users = adminService.getAllUsers(pageable);

        return ResponseEntity.ok(
                ApiResponse.success("Danh sach nguoi dung", users)
        );
    }


    //xem ds san pham
    @GetMapping("/products")
    public ResponseEntity<ApiResponse<Page<AdminProductResponse>>> getAllProducts(
            @PageableDefault(page = 0, size = 3, sort = "productId",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        Page<AdminProductResponse> products = adminService.getAllProducts(pageable);

        return  ResponseEntity.ok(ApiResponse.success("Danh sach san pham", products));
    }

    //get product
    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<AdminProductResponse>> getProductById(
            @PathVariable Long productId) {

        AdminProductResponse product = adminService.getProductById(productId);

        return ResponseEntity.ok(ApiResponse.success("Thông tin sản phẩm", product));
    }

    //them sp
    @PostMapping
    public ResponseEntity<ApiResponse<AdminProductResponse>> addProduct(
            @Valid @RequestBody ProductRequest productRequest,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        AdminProductResponse response = adminService.addProduct(productRequest, userPrincipal);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.created("Them san pham thanh cong", response));
    }

    //sua sp
    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponse<AdminProductResponse>> updateProduct(
            @PathVariable Long productId,
            @Valid @RequestBody ProductRequest productRequest,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        AdminProductResponse response = adminService.updateProduct(productId, productRequest, userPrincipal);

        return ResponseEntity.ok(ApiResponse.success("Cap nhat san pham thanh cong", response));
    }

}
