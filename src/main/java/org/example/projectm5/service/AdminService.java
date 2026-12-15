package org.example.projectm5.service;

import jakarta.transaction.Transactional;
import org.example.projectm5.exception.CustomEx.BadRequestEx;
import org.example.projectm5.exception.CustomEx.DuplicateResourceException;
import org.example.projectm5.exception.CustomEx.ResourceNotFoundException;
import org.example.projectm5.model.dto.request.ProductRequest;
import org.example.projectm5.model.dto.response.AdminProductResponse;
import org.example.projectm5.model.dto.response.AdminUserResponse;
import org.example.projectm5.model.entity.Category;
import org.example.projectm5.model.entity.Product;
import org.example.projectm5.model.entity.User;
import org.example.projectm5.repository.CategoryRepository;
import org.example.projectm5.repository.ProductRepository;
import org.example.projectm5.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.example.projectm5.security.UserPrincipal;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final UserRepository userRepository;
private final ProductRepository productRepository;
private  final CategoryRepository categoryRepository;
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

//them san pham
@Transactional
    public AdminProductResponse addProduct(ProductRequest productRequest, UserPrincipal userPrincipal){
        //tim admin
        User admin = userRepository.findByEmail(userPrincipal.getUsername()).orElseThrow(()->
                new ResourceNotFoundException("Khong tim thay Admin"));
        //check ten sp, sku
        if (productRepository.existsByProductNameIgnoreCaseAndIsDeletedFalse(productRequest.getProductName())){
            throw new DuplicateResourceException("Ten sp da ton tai");
        }

        if (productRepository.existsBySkuAndIsDeletedFalse(productRequest.getSku())){
            throw new DuplicateResourceException("Sku da ton tai");
        }
        //check category
        Category category = categoryRepository.findById(productRequest.getCategoryId()).orElseThrow(()->
                new ResourceNotFoundException("Khong tim thay Category co ID :"+ productRequest.getCategoryId()));

       if (category.getStatus() == false){
           throw new BadRequestEx("Danh muc da ngung kinh doanh");
       }
        //+luu admin
        Product product = Product.builder()
                .sku(productRequest.getSku())
                .productName(productRequest.getProductName())
                .description(productRequest.getDescription())
                .unitPrice(productRequest.getUnitPrice())
                .stockQuantity(productRequest.getStockQuantity())
                .image(productRequest.getImage())
                .category(category)
                .createdBy(admin).build();

        Product savedProduct =  productRepository.save(product);

        return AdminProductResponse.builder()
                .productId(savedProduct.getProductId())
                .productName(savedProduct.getProductName())
                .sku(savedProduct.getSku())
                .description(savedProduct.getDescription())
                .stockQuantity(savedProduct.getStockQuantity())
                .unitPrice(savedProduct.getUnitPrice())
                .image(savedProduct.getImage())
                .createdAt(savedProduct.getCreatedAt())
                .build();

    }

    //update sp
    @Transactional
    public AdminProductResponse updateProduct(Long productId, ProductRequest productRequest, UserPrincipal userPrincipal){
        //tim admin
        User admin = userRepository.findByEmail(userPrincipal.getUsername()).orElseThrow(()->
                new ResourceNotFoundException("Khong tim thay Admin"));
        Product product = productRepository.findByIdAndNotDeleted(productId).orElseThrow(()->
                new ResourceNotFoundException("khong tim thay san pham"));
        //check name sku
        if (productRepository.existsBySkuAndIsDeletedFalseAndProductIdNot(productRequest.getSku(),productId )){
            throw new DuplicateResourceException("Sku da ton tai");
        }
        if (productRepository.existsByProductNameIgnoreCaseAndIsDeletedFalseAndProductIdNot(productRequest.getProductName(), productId)){
            throw new DuplicateResourceException("Ten sp da ton tai");
        }
        //check category khong ton tai, ngung kd
        Category category = categoryRepository.findById(productRequest.getCategoryId()).orElseThrow(()->
                new ResourceNotFoundException("Khong tim thay Category co ID :"+ productRequest.getCategoryId()));

        if (category.getStatus() == false){
            throw new BadRequestEx("Danh muc da ngung kinh doanh");
        }

        product.setSku(productRequest.getSku());
        product.setProductName(productRequest.getProductName());
        product.setDescription(productRequest.getDescription());
        product.setUnitPrice(productRequest.getUnitPrice());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setImage(productRequest.getImage());
        product.setCategory(category);
        product.setUpdatedBy(admin);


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
