package com.warehouse.warehouse_management.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleRequestDto {
    @NotNull(message = "Quantity is required")
    @Min(value = 1)
    private Integer quantity;
}
