package com.demo.repository;

import com.demo.model.CoffeeItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoffeeItemRepository extends JpaRepository<CoffeeItem, Long> {
}
