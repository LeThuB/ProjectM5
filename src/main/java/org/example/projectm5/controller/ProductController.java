package org.example.projectm5.controller;

import org.example.projectm5.model.dto.response.ApiResponse;
import org.example.projectm5.model.dto.response.ProductResponse;
import org.example.projectm5.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api.myservice.com/v1/products")

public class ProductController {
private final ProductService productService;
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProductResponse>>> getProducts(
          //so trang bat dau tu 0
            @PageableDefault(page = 0, size = 3, sort = "productId", direction = Sort.Direction.DESC)
            Pageable pageable) {

        Page<ProductResponse> products = productService.getProducts(pageable);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Danh sach san pham",products));
    }

    //xem p theo id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getById(@PathVariable Long id){
        ProductResponse productResponse = productService.getById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Thong tin san pham",productResponse));
    }
}
