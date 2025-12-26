package com.demo.controller;

import com.demo.model.CoffeeItem;
import com.demo.service.CoffeeItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coffee")
@CrossOrigin(origins = "http://localhost:3000")
public class CoffeeItemController {

    private final CoffeeItemService service;

    public CoffeeItemController(CoffeeItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<CoffeeItem> getAllCoffee() {
        return service.getAllCoffee();
    }

    @PostMapping
    public CoffeeItem addCoffee(@RequestBody CoffeeItem coffeeItem) {
        return service.addCoffeeItem(coffeeItem);
    }
}
