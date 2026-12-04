package Controller;

import Model.Dto.Request.CartRequest;
import Model.Dto.Resonse.ApiResponse;
import Model.Dto.Resonse.CartResponse;
import Security.UserPrincipal;
import Service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api.myservice.com/v1/user/cart")
public class CartController {

    private final CartService cartService;

    //xem gio
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<CartResponse>>> getCartItems(
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        Long userId = userPrincipal.getId();
        List<CartResponse> carts = cartService.getCarts(userId);
        ApiResponse<List<CartResponse>> response = ApiResponse.<List<CartResponse>>builder()
                .status(200)
                .message("Danh sach san pham trong gio ")
                .data(carts)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    //them sp vao gio
    @PostMapping("/add")

        public ResponseEntity<ApiResponse<List<CartResponse>>> addToCart(
                @AuthenticationPrincipal UserPrincipal userPrincipal,
                @Valid @RequestBody CartRequest request) {

            Long userId = userPrincipal.getId();

            List<CartResponse> cartResponse = cartService.addToCart(userId, request);

            ApiResponse<List<CartResponse>> response = ApiResponse.<List<CartResponse>>builder()
                    .status(200)
                    .message("Them san pham vao gio hang thanh cong")
                    .data(cartResponse)
                    .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }



}
