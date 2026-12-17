package product.management.system.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductResponseDto {
    private Long productId;
    private String productName;
    private String category;
    private BigDecimal price;
    private Integer quantity;
}