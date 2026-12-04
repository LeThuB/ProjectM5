package Controller;

import Model.Dto.Resonse.ApiResponse;
import Model.Dto.Resonse.ProductResponse;
import Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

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

        ApiResponse<Page<ProductResponse>> response = ApiResponse
                .<Page<ProductResponse>>builder()
                .status(200)
                .message("Danh sách sản phẩm")
                .data(products)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    //xem theo id
    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductResponse>> getById(@PathVariable Long id){
        ProductResponse productResponse = productService.getById(id);
        ApiResponse<ProductResponse> response = ApiResponse.<ProductResponse>builder()
                .status(200)
                .message("Thong tin san pham")
                .data(productResponse)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }



}
