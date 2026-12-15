package org.example.projectm5.service;

import org.example.projectm5.exception.CustomEx.ResourceNotFoundException;
import org.example.projectm5.model.dto.response.ProductResponse;
import org.example.projectm5.model.entity.Product;
import org.example.projectm5.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ProductService {

    private final ProductRepository productRepository;

    //xem danh sach duoc ban
public Page<ProductResponse> getProducts(Pageable pageable) {
    Page<Product> products = productRepository.findAll(pageable);

    return products.map(product -> new ProductResponse(
            product.getProductId(),
            product.getProductName(),
            product.getDescription(),
            product.getUnitPrice(),
            product.getImage()));
}

//xem sp theo id
public ProductResponse getById(Long id){
    Product product = productRepository.findByIdAndNotDeleted(id).orElseThrow(()->
            new ResourceNotFoundException("Khong tim thay san pham co ID "+ id));
    ProductResponse productResponse = ProductResponse.builder()
            .productId(product.getProductId())
            .productName(product.getProductName())
            .description(product.getDescription())
            .unitPrice(product.getUnitPrice())
            .image(product.getImage())
            .build();
    return productResponse;
}


}

