package Service;

import Exception.CustomEx.ResourceNotFoundException;
import Model.Dto.Request.CartRequest;
import Model.Dto.Resonse.CartResponse;
import Model.Entity.Product;
import Model.Entity.ShoppingCart;
import Model.Entity.User;
import Repository.CartRepository;
import Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
private final ProductRepository productRepository;

   //xem sp trong gio
    public List<CartResponse> getCarts(Long userId) {

        List<ShoppingCart> carts = cartRepository.findByUSerUserId(userId);

        return carts.stream()
                .map(item -> CartResponse.builder()
                        .productId(item.getProduct().getProductId())
                        .productName(item.getProduct().getProductName())
                        .quantity(item.getQuantity())
                        .createdAt(item.getCreatedAt())
                        .build())
                .toList();
    }

    //them sp vao gio
    public List<CartResponse> addToCart(Long userId, CartRequest request) {

        Product product = productRepository.findById(request.getProductId()).orElseThrow(() ->
                new ResourceNotFoundException("Khong tim thay san pham"));

        ShoppingCart cart = cartRepository.findByUserUserIdAndProductProductId(userId, request.getProductId())
                .orElse(null);
        if (cart != null) {
            cart.setQuantity(cart.getQuantity() + request.getQuantity());

        } else {

           cart = new ShoppingCart();
            User user = new User();
            user.setUserId(userId);
            cart.setUser(user);
            cart.setProduct(product);
            cart.setQuantity(request.getQuantity());
        }
        cartRepository.save(cart);
        List<ShoppingCart> carts = cartRepository.findByUSerUserId(userId);

        return carts.stream().map(item -> CartResponse.builder()
                .productId(item.getProduct().getProductId())
                .productName(item.getProduct().getProductName())
                .quantity(item.getQuantity())
                .createdAt(item.getCreatedAt())
                .build()
        ).toList();
    }


}
