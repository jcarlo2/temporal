package com.temporal.test.repository;

import com.temporal.test.model.FoodOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodOrderItemRepository extends JpaRepository<FoodOrderItem, Long> {
}
