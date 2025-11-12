package com.warehouse.warehouse_management.service;

import com.warehouse.warehouse_management.dto.*;
import com.warehouse.warehouse_management.exception.*;
import com.warehouse.warehouse_management.model.*;
import com.warehouse.warehouse_management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VariantService {
    private final VariantRepository variantRepository;
    private final ItemRepository itemRepository;

    @Transactional(readOnly = true)
    public List<VariantResponseDto> getAllVariants() {
        return variantRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public VariantResponseDto getVariantById(Long id) {
        return convertToDto(variantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Variant not found with id: " + id)));
    }

    @Transactional(readOnly = true)
    public List<VariantResponseDto> getVariantsByItemId(Long itemId) {
        if (!itemRepository.existsById(itemId)) {
            throw new ResourceNotFoundException("Item not found with id: " + itemId);
        }
        return variantRepository.findByItemId(itemId).stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Transactional
    public VariantResponseDto createVariant(Long itemId, VariantRequestDto dto) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + itemId));
        if (variantRepository.existsBySku(dto.getSku())) {
            throw new IllegalArgumentException("SKU already exists: " + dto.getSku());
        }
        Variant variant = new Variant();
        variant.setItem(item);
        variant.setName(dto.getName());
        variant.setSku(dto.getSku());
        variant.setPrice(dto.getPrice());
        variant.setStockQuantity(dto.getStockQuantity());
        return convertToDto(variantRepository.save(variant));
    }

    @Transactional
    public VariantResponseDto updateVariant(Long id, VariantRequestDto dto) {
        Variant variant = variantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Variant not found with id: " + id));
        if (!variant.getSku().equals(dto.getSku()) && variantRepository.existsBySku(dto.getSku())) {
            throw new IllegalArgumentException("SKU already exists: " + dto.getSku());
        }
        variant.setName(dto.getName());
        variant.setSku(dto.getSku());
        variant.setPrice(dto.getPrice());
        variant.setStockQuantity(dto.getStockQuantity());
        return convertToDto(variantRepository.save(variant));
    }

    @Transactional
    public void deleteVariant(Long id) {
        if (!variantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Variant not found with id: " + id);
        }
        variantRepository.deleteById(id);
    }

    @Transactional
    public VariantResponseDto processSale(Long id, SaleRequestDto dto) {
        Variant variant = variantRepository.findByIdWithLock(id)
                .orElseThrow(() -> new ResourceNotFoundException("Variant not found with id: " + id));
        if (variant.getStockQuantity() < dto.getQuantity()) {
            throw new InsufficientStockException(
                    String.format("Insufficient stock. Available: %d, Requested: %d",
                            variant.getStockQuantity(), dto.getQuantity()));
        }
        variant.setStockQuantity(variant.getStockQuantity() - dto.getQuantity());
        return convertToDto(variantRepository.save(variant));
    }

    @Transactional
    public VariantResponseDto restockVariant(Long id, SaleRequestDto dto) {
        Variant variant = variantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Variant not found with id: " + id));
        variant.setStockQuantity(variant.getStockQuantity() + dto.getQuantity());
        return convertToDto(variantRepository.save(variant));
    }

    private VariantResponseDto convertToDto(Variant v) {
        VariantResponseDto dto = new VariantResponseDto();
        dto.setId(v.getId());
        dto.setItemId(v.getItem().getId());
        dto.setItemName(v.getItem().getName());
        dto.setName(v.getName());
        dto.setSku(v.getSku());
        dto.setPrice(v.getPrice());
        dto.setStockQuantity(v.getStockQuantity());
        dto.setCreatedAt(v.getCreatedAt());
        dto.setUpdatedAt(v.getUpdatedAt());
        return dto;
    }

}
