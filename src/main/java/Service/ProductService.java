package Service;

import Exception.CustomEx.ResourceNotFoundException;
import Model.Dto.Resonse.ProductResponse;
import Model.Entity.Product;
import Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ProductService {

    private final ProductRepository productRepository;

    //xem danh sach phan trang sap xep
public Page<ProductResponse> getProducts(Pageable pageable) {
    Page<Product> products = productRepository.findAll(pageable);

    return products.map(product -> new ProductResponse(
            product.getProductId(),
            product.getSku(),
            product.getProductName(),
            product.getDescription(),
            product.getUnitPrice(),
            product.getImage(),
            product.getStockQuantity(),
            product.getCategory().getCategoryId(),
            product.getCategory().getCategoryName(),
            product.getCreatedAt()));
}

//xem theo id
public ProductResponse getById(Long id){
    Product product = productRepository.findById(id).orElseThrow(()->
            new ResourceNotFoundException("Khong tim thay san pham co ID "+ id));
    ProductResponse productResponse = ProductResponse.builder()
            .productId(product.getProductId())
            .sku(product.getSku())
            .productName(product.getProductName())
            .description(product.getDescription())
            .unitPrice(product.getUnitPrice())
            .image(product.getImage())
            .stockQuantity(product.getStockQuantity())
            .categoryId(product.getCategory().getCategoryId())
            .categoryName(product.getCategory().getCategoryName())
            .createdAt(product.getCreatedAt())
            .build();
    return productResponse;
}

}

