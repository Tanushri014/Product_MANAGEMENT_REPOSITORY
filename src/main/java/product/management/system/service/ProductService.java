package product.management.system.service;

import org.springframework.data.domain.Page;

import product.management.system.dto.ProductRequestDto;
import product.management.system.dto.ProductResponseDto;

public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto dto);

    ProductResponseDto getProductById(Long id);

    ProductResponseDto updateProduct(Long id, ProductRequestDto dto);

    void deleteProduct(Long id);

    Page<ProductResponseDto> getAllProducts(int page, int size, String sortBy, String direction);

    // New: category-wise search with pagination and sorting
    Page<ProductResponseDto> getProductsByCategory(String category, int page, int size,
                                                   String sortBy, String direction);
}