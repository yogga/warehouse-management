package com.warehouse.warehouse_management.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemResponseDto {
    private Long id;
    private String name;
    private String description;
    private List<VariantResponseDto> variants;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
