package com.warehouse.warehouse_management.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VariantResponseDto {
    private Long id;
    private Long itemId;
    private String itemName;
    private String name;
    private String sku;
    private BigDecimal price;
    private Integer stockQuantity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
