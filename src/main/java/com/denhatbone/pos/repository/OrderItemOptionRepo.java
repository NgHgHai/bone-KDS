package com.denhatbone.pos.repository;

import com.denhatbone.pos.entity.OrderItemOptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemOptionRepo extends JpaRepository<OrderItemOptionEntity,Long> {
}
