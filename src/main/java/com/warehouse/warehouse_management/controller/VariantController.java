package com.warehouse.warehouse_management.controller;

import com.warehouse.warehouse_management.dto.*;
import com.warehouse.warehouse_management.service.VariantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VariantController {
    private final VariantService variantService;

    @GetMapping("/variants")
    public ResponseEntity<List<VariantResponseDto>> getAllVariants() {
        return ResponseEntity.ok(variantService.getAllVariants());
    }

    @GetMapping("/variants/{id}")
    public ResponseEntity<VariantResponseDto> getVariantById(@PathVariable Long id) {
        return ResponseEntity.ok(variantService.getVariantById(id));
    }

    @GetMapping("/items/{itemId}/variants")
    public ResponseEntity<List<VariantResponseDto>> getVariantsByItemId(@PathVariable Long itemId) {
        return ResponseEntity.ok(variantService.getVariantsByItemId(itemId));
    }

    @PostMapping("/items/{itemId}/variants")
    public ResponseEntity<VariantResponseDto> createVariant(@PathVariable Long itemId, @Valid @RequestBody VariantRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(variantService.createVariant(itemId, dto));
    }

    @PutMapping("/variants/{id}")
    public ResponseEntity<VariantResponseDto> updateVariant(@PathVariable Long id, @Valid @RequestBody VariantRequestDto dto) {
        return ResponseEntity.ok(variantService.updateVariant(id, dto));
    }

    @DeleteMapping("/variants/{id}")
    public ResponseEntity<Void> deleteVariant(@PathVariable Long id) {
        variantService.deleteVariant(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/variants/{id}/sell")
    public ResponseEntity<VariantResponseDto> processSale(@PathVariable Long id, @Valid @RequestBody SaleRequestDto dto) {
        return ResponseEntity.ok(variantService.processSale(id, dto));
    }

    @PostMapping("/variants/{id}/restock")
    public ResponseEntity<VariantResponseDto> restockVariant(@PathVariable Long id, @Valid @RequestBody SaleRequestDto dto) {
        return ResponseEntity.ok(variantService.restockVariant(id, dto));
    }
}
