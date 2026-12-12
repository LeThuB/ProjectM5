package projectM5.service;

import projectM5.exception.CustomEx.ResourceNotFoundException;
import projectM5.model.dto.response.AdminProductResponse;
import projectM5.model.dto.response.AdminUserResponse;
import projectM5.model.dto.response.ProductResponse;
import projectM5.model.entity.Product;
import projectM5.model.entity.User;
import projectM5.repository.ProductRepository;
import projectM5.repository.RoleRepository;
import projectM5.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
private final ProductRepository productRepository;
    //xem user
    public Page<AdminUserResponse> getAllUsers(Pageable pageable) {

        Page<User> users = userRepository.findAll(pageable);
        return users.map(user -> AdminUserResponse.builder()
                .id(user.getUserId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullname())
                .avatar(user.getAvatar())
                .address(user.getAddress())
                .phone(user.getPhone())
                .roles(user.getRoles())
                .status(user.getStatus())
                .isDeleted(user.getIsDeleted())
                .build());
    }
//xem ds san pham
public Page<AdminProductResponse> getAllProducts(Pageable pageable) {

    Page<Product> products = productRepository.findAllProducts(pageable);

    return products.map(product -> AdminProductResponse.builder()
            .productId(product.getProductId())
            .productName(product.getProductName())
            .sku(product.getSku())
            .description(product.getDescription())
            .stockQuantity(product.getStockQuantity())
            .unitPrice(product.getUnitPrice())
            .image(product.getImage())
            .createdAt(product.getCreatedAt())
            .updatedAt(product.getUpdatedAt())
            .build());

}
//xem product theo id
public AdminProductResponse getProductById(Long productId) {

    Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ResourceNotFoundException(
                            "Không tìm thấy sản phẩm co ID: " + productId));

    return AdminProductResponse.builder()
            .productId(product.getProductId())
            .productName(product.getProductName())
            .sku(product.getSku())
            .description(product.getDescription())
            .stockQuantity(product.getStockQuantity())
            .unitPrice(product.getUnitPrice())
            .image(product.getImage())
            .createdAt(product.getCreatedAt())
            .updatedAt(product.getUpdatedAt())
            .build();
}
}
