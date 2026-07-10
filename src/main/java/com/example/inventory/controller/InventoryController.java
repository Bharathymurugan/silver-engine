package com.example.inventory.controller;

import com.example.inventory.repository.InventoryRepository;
import com.example.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


    @RestController
    @RequestMapping("/inventory")
    public class InventoryController {

        @Autowired
        InventoryService service;

        @GetMapping("/check/{product}")

        public Boolean check(
                @PathVariable String product){

            return service.checkProduct(product);

        }

    }

