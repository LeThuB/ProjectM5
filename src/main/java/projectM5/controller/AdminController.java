package projectM5.controller;

import org.springframework.web.bind.annotation.PathVariable;
import projectM5.model.dto.response.AdminProductResponse;
import projectM5.model.dto.response.AdminUserResponse;
import projectM5.model.dto.response.ApiResponse;
import projectM5.model.dto.response.ProductResponse;
import projectM5.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api.myservice.com/v1/admin")
@RequiredArgsConstructor

public class AdminController {
    private final AdminService adminService;

    //xem ds user
    @GetMapping("/users")
    public ResponseEntity<ApiResponse<Page<AdminUserResponse>>> getAllUsers(
            @PageableDefault(page = 0, size = 3, sort = "userId",
                    direction = Sort.Direction.ASC
            ) Pageable pageable) {

        Page<AdminUserResponse> users = adminService.getAllUsers(pageable);

        return ResponseEntity.ok( ApiResponse.success("Danh sach nguoi dung", users));
    }

    //xem ds san pham
    @GetMapping("/products")
    public ResponseEntity<ApiResponse<Page<AdminProductResponse>>> getAllProducts(
            @PageableDefault(page = 0, size = 10, sort = "productId",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        Page<AdminProductResponse> products = adminService.getAllProducts(pageable);

        return  ResponseEntity.ok(ApiResponse.success("Danh sach san pham", products));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<AdminProductResponse>> getProductById(
            @PathVariable Long productId) {

        AdminProductResponse product = adminService.getProductById(productId);

        return ResponseEntity.ok(ApiResponse.success("Thông tin sản phẩm", product));
    }

}
