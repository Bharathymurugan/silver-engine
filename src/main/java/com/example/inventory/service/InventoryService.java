package com.example.inventory.service;

import com.example.inventory.entity.Inventory;
import com.example.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class InventoryService {

    @Autowired
    private InventoryRepository repository;

    public boolean checkProduct(String product) {

        Inventory inventory = repository.findByProductName(product);

        if (inventory == null) {
            return false;
        }

        return inventory.getQuantity() > 0;
    }
}
