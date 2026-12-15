package projectM5.service;

import projectM5.exception.CustomEx.BadRequestEx;
import projectM5.exception.CustomEx.ResourceNotFoundException;
import projectM5.model.entity.*;
import projectM5.model.dto.request.CartRequest;
import projectM5.model.dto.request.CheckoutRequest;
import projectM5.model.dto.request.UpdateCartRequest;
import projectM5.model.dto.response.CartResponse;
import projectM5.model.dto.response.CheckoutResponse;
import projectM5.repository.CartRepository;
import projectM5.repository.OrderDetailRepository;
import projectM5.repository.OrderRepository;
import projectM5.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

private final OrderRepository orderRepository;
private  final OrderDetailRepository orderDetailRepository;
    private final CartRepository cartRepository;
private final ProductRepository productRepository;
private  final AddressService addressService;
   //xem sp trong gio
    public List<CartResponse> getCarts(Long userId) {

        List<ShoppingCart> carts = cartRepository.findByUserUserId(userId);

        return carts.stream()
                .map(item -> CartResponse.builder()
                        .cartId(item.getCartId())
                        .productId(item.getProduct().getProductId())
                        .productName(item.getProduct().getProductName())
                        .quantity(item.getQuantity())
                        .createdAt(item.getCreatedAt())
                        .build())
                .toList();
    }

    //them sp vao gio
    @Transactional
    public List<CartResponse> addToCart(Long userId, CartRequest request) {

        //kiem tra sp ton tai
        Product product = productRepository.findByIdAndNotDeleted(request.getProductId()).orElseThrow(() ->
                new ResourceNotFoundException("Khong tim thay san pham"));
       //check category
        if (!Boolean.TRUE.equals(product.getCategory().getStatus())) //neu false or null
        {
            throw new BadRequestEx("Danh mục đã ngừng kinh doanh");
        }
        //tim sp trong gio co cong them chua co tao moi
        ShoppingCart cart = cartRepository.findByUserUserIdAndProductProductId(userId, request.getProductId())
                .orElse(null);

        int totalQuantity ;
        if (cart != null) {
            totalQuantity = cart.getQuantity() + request.getQuantity();

        } else {
            totalQuantity = request.getQuantity();
            cart =new ShoppingCart();
            User user = new User();

            user.setUserId(userId);
            cart.setProduct(product);
            cart.setUser(user);
        }
        //check ton kho
        if (totalQuantity > product.getStockQuantity()) {
            throw new BadRequestEx("Số lượng tồn kho không đủ");
        }
        cart.setQuantity(totalQuantity);
        cartRepository.save(cart);

        List<ShoppingCart> carts = cartRepository.findByUserUserId(userId);

        return carts.stream().map(item -> CartResponse.builder()
                .cartId(item.getCartId())
                .productId(item.getProduct().getProductId())
                .productName(item.getProduct().getProductName())
                .quantity(item.getQuantity())
                .createdAt(item.getCreatedAt())
                .build()
        ).toList();
    }

//thay doi so luong 1 sp
@Transactional
public CartResponse updateCart(Long userId, Long cartId, UpdateCartRequest request) {

        //kiem tra sp ton tai trog gio cua user
    ShoppingCart cart = cartRepository.findByCartIdAndUserUserId(cartId, userId).orElseThrow(() ->
                    new ResourceNotFoundException("Khong tim thay san pham trong gio hang"));
    // Lấy product
    Product product = cart.getProduct();
    //check sp not delete category status
    if (product.getIsDeleted() == true){
        throw new ResourceNotFoundException("San pham khong ton tai");
    }
    if (!Boolean.TRUE.equals(product.getCategory().getStatus())) //neu false or null
    {
        throw new BadRequestEx("Danh mục đã ngừng kinh doanh");
    }
    if (request.getQuantity() > cart.getProduct().getStockQuantity()) {
        throw new BadRequestEx("Số lượng tồn kho không đủ");
    }
    cart.setQuantity(request.getQuantity());
    cartRepository.save(cart);

    return  CartResponse.builder()
            .cartId(cart.getCartId())
            .productId(cart.getProduct().getProductId())
            .productName(cart.getProduct().getProductName())
            .quantity(cart.getQuantity())
            .build();

}
//xoa
@Transactional
public void deleteCart(Long userId, Long cartId) {

    ShoppingCart cart = cartRepository.findByCartIdAndUserUserId(cartId, userId)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Khong tim thay san pham trong gio hang"));

    cartRepository.delete(cart);
}

//dat hang
@Transactional
    public CheckoutResponse checkout(Long userId, CheckoutRequest request) {

        // Lấy giỏ hàng của người dùng
        List<ShoppingCart> carts = cartRepository.findByUserUserId(userId);

        if (carts == null || carts.isEmpty()) {
            throw new ResourceNotFoundException("Giỏ hàng đang trống");
        }

        BigDecimal totalPrice = BigDecimal.ZERO;
        List<OrderDetail> details = new ArrayList<>();

       //kiem tra tung san pham, khoa du lieu
        for (ShoppingCart cart : carts) {
            Long productId = cart.getProduct().getProductId();
            Product product = productRepository.findByIdForUpdate(productId).orElseThrow(() ->
                    new ResourceNotFoundException("Sản phẩm không tồn tại"));

            //check sp isdeleted
            if (product.getIsDeleted() == true){
                throw new ResourceNotFoundException("San pham khong ton tai");
            }
            //check category
            if (!Boolean.TRUE.equals(product.getCategory().getStatus())) //neu false or null
            {
                throw new BadRequestEx("Danh mục đã ngừng kinh doanh");
            }
            // kiem tra so luong dat
            if (cart.getQuantity() == null || cart.getQuantity() <= 0) {
                throw new BadRequestEx("Số lượng sản phẩm không hợp lệ");
            }

            // check ton kho
            if (product.getStockQuantity() < cart.getQuantity()) {
                throw new BadRequestEx("Sản phẩm " + product.getProductName() + " không đủ số lượng trong kho");
            }
            BigDecimal subtotal = product.getUnitPrice()
                    .multiply(BigDecimal.valueOf(cart.getQuantity()));
            totalPrice = totalPrice.add(subtotal);

            //tru ton kho
            product.setStockQuantity(product.getStockQuantity() - cart.getQuantity());
            //  Tạo Orderdetail
            OrderDetail detail = OrderDetail.builder()
                    .product(product)
                    .name(product.getProductName())
                    .unitPrice(product.getUnitPrice())
                    .orderQuantity(cart.getQuantity())
                    .build();

            details.add(detail);
        }
        Order order = Order.builder()
                .user(carts.get(0).getUser()) //cac ban ghi deu thuoc 1 user nen chi can lay dong dau tien
                .totalPrice(totalPrice)
                .status(OrderStatus.WAITING)
                .receiveName(request.getReceiveName())
                .receiveAddress(request.getReceiveAddress())
                .receivePhone(request.getReceivePhone())
                .note(request.getNote())
                .build();

        order = orderRepository.save(order);

        //luu dia chi neu chua ton tai
    addressService.saveAddressIfNotExists(carts.get(0).getUser(), request.getReceiveAddress(),
            request.getReceivePhone(),request.getReceiveName());
        // Gắn Order vào từng OrderDetail
        for (OrderDetail detail : details) {
            detail.setOrder(order);
        }
        orderDetailRepository.saveAll(details);

       //xoa gio hang
        cartRepository.deleteByUserUserId(userId);

        return CheckoutResponse.builder()
                .orderId(order.getOrderId())
                .totalPrice(order.getTotalPrice())
                .receiveName(order.getReceiveName())
                .receiveAddress(order.getReceiveAddress())
                .receivePhone(order.getReceivePhone())
                .createdAt(order.getCreatedAt())
                .receivedAt(order.getReceivedAt()).build();
    }

    }