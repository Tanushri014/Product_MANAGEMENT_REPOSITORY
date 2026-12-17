package product.management.system.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import product.management.system.dto.ProductRequestDto;
import product.management.system.dto.ProductResponseDto;
import product.management.system.entity.Product;
import product.management.system.exception.DuplicateResourceException;
import product.management.system.exception.ResourceNotFoundException;
import product.management.system.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("productId", "productName", "category", "price", "quantity");

    @Override
    @Transactional
    public ProductResponseDto createProduct(ProductRequestDto dto) {

        // check duplicate (same name in same category) -> 409
        if (productRepository.existsByProductNameIgnoreCaseAndCategoryIgnoreCase(
                dto.getProductName(), dto.getCategory())) {
            throw new DuplicateResourceException("Product already exists in this category");
        }

        Product p = new Product();
        p.setProductName(dto.getProductName());
        p.setCategory(dto.getCategory());
        p.setPrice(dto.getPrice());
        p.setQuantity(dto.getQuantity());
        // productId is generated automatically

        Product saved = productRepository.save(p);
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return mapToResponse(product);
    }

    @Override
    @Transactional
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {
        // 1. find product (404)
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        // 2. name or category changed, and another product already has that combo? (409)
        boolean nameOrCategoryChanged =
                !product.getProductName().equalsIgnoreCase(dto.getProductName())
                || !product.getCategory().equalsIgnoreCase(dto.getCategory());

        if (nameOrCategoryChanged
                && productRepository.existsByProductNameIgnoreCaseAndCategoryIgnoreCase(
                        dto.getProductName(), dto.getCategory())) {
            throw new DuplicateResourceException("Product already exists in this category");
        }

        // 3. update values
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        // 4. save and return
        return mapToResponse(productRepository.save(product));
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        productRepository.delete(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getAllProducts(int page, int size, String sortBy, String direction) {
        Pageable pageable = buildPageable(page, size, sortBy, direction);
        return productRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getProductsByCategory(String category, int page, int size,
                                                          String sortBy, String direction) {
        Pageable pageable = buildPageable(page, size, sortBy, direction);
        return productRepository.findByCategory(category.trim(), pageable).map(this::mapToResponse);
    }

    // shared by both list methods: validates page, size, sortBy and builds the Pageable
    private Pageable buildPageable(int page, int size, String sortBy, String direction) {
        // sortBy must be in the whitelist, else fall back to a safe default
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            sortBy = "productId";
        }

        page = Math.max(page, 0);                    // negative page -> 0
        size = Math.min(Math.max(size, 1), 100);     // size between 1 and 100

        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return PageRequest.of(page, size, sort);
    }

    private ProductResponseDto mapToResponse(Product p) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setProductId(p.getProductId());
        dto.setProductName(p.getProductName());
        dto.setCategory(p.getCategory());
        dto.setPrice(p.getPrice());
        dto.setQuantity(p.getQuantity());
        return dto;
    }
}