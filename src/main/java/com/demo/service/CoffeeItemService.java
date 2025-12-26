package com.demo.service;

import com.demo.model.CoffeeItem;
import com.demo.repository.CoffeeItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeItemService {

    private final CoffeeItemRepository repository;

    public CoffeeItemService(CoffeeItemRepository repository) {
        this.repository = repository;
    }

    public List<CoffeeItem> getAllCoffee() {
        return repository.findAll();
    }

    public CoffeeItem addCoffeeItem(CoffeeItem coffeeItem) {
        return repository.save(coffeeItem);
    }
}
