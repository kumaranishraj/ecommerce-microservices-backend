package com.ecommerce.inventory.service;

import com.ecommerce.inventory.exception.BadRequestException;
import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    @Transactional
    public void reduceStock(String productId, int quantity, Long userId) {

        Inventory inventory = inventoryRepository
                .findByProductId(productId)
                .orElseGet(() -> Inventory.builder()
                        .productId(productId)
                        .availableQuantity(100) // initial stock
                        .build()
                );

        if (inventory.getAvailableQuantity() < quantity) {
            throw new BadRequestException(
                    "Insufficient stock for userId=" + userId
            );
        }

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity() - quantity
        );

        inventoryRepository.save(inventory);
    }


    public Inventory getInventory(String productId) {
        return inventoryRepository
                .findByProductId(productId)
                .orElseThrow(() -> new BadRequestException("Product not found"));
    }
}
