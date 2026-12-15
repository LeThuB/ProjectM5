package org.example.projectm5.controller;

import org.example.projectm5.model.dto.request.CartRequest;
import org.example.projectm5.model.dto.request.CheckoutRequest;
import org.example.projectm5.model.dto.request.UpdateCartRequest;
import org.example.projectm5.model.dto.response.ApiResponse;
import org.example.projectm5.model.dto.response.CartResponse;
import org.example.projectm5.model.dto.response.CheckoutResponse;
import org.example.projectm5.security.UserPrincipal;
import org.example.projectm5.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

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

        return ResponseEntity.ok(ApiResponse.success("Danh sach san pham",carts));

    }

    //them sp vao gio
    @PostMapping("/add")

        public ResponseEntity<ApiResponse<List<CartResponse>>> addToCart(
                @AuthenticationPrincipal UserPrincipal userPrincipal,
                @Valid @RequestBody CartRequest request) {

            Long userId = userPrincipal.getId();

            List<CartResponse> cartResponse = cartService.addToCart(userId, request);

        return ResponseEntity.ok(ApiResponse.success("Them san pham thanh cong",cartResponse));
    }

//thay doi so luong
@PutMapping("/{cartId}")
public ResponseEntity<ApiResponse<CartResponse>> updateCart(
        @PathVariable Long cartId,
        @Valid @RequestBody UpdateCartRequest request,
        @AuthenticationPrincipal UserPrincipal userPrincipal) {

    Long userId = userPrincipal.getId();

    CartResponse responseCart = cartService.updateCart(userId, cartId, request);

    return ResponseEntity.ok(ApiResponse.success("Thay doi so luong sp thanh cong",responseCart));

}

//xoa san pham khoi gio
@DeleteMapping("/{cartId}")
public ResponseEntity<ApiResponse<Void>> deleteCart(
        @PathVariable Long cartId,
        @AuthenticationPrincipal UserPrincipal userPrincipal) {

    Long userId = userPrincipal.getId();
    cartService.deleteCart(userId, cartId);

    return ResponseEntity.ok(ApiResponse.success("Xoa san pham thanh cong",null));
}

//dat hang
    @PostMapping("/checkout")
    public ResponseEntity<ApiResponse<CheckoutResponse>> checkout(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @Valid @RequestBody CheckoutRequest request){
        Long userId = userPrincipal.getId();
       CheckoutResponse checkoutResponse = cartService.checkout(userId,request);

        return ResponseEntity.ok(ApiResponse.success("Dat hang thanh cong",checkoutResponse));

    }


}
