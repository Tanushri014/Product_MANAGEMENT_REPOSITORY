package product.management.system.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import product.management.system.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Category-wise search (required @Query), with pagination and sorting
    @Query("SELECT p FROM Product p WHERE LOWER(p.category) = LOWER(:category)")
    Page<Product> findByCategory(@Param("category") String category, Pageable pageable);

    // Optional: duplicate check (same product name within the same category)
    boolean existsByProductNameIgnoreCaseAndCategoryIgnoreCase(String productName, String category);
}