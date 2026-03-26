package com.denhatbone.pos.repository;

import com.denhatbone.pos.entity.MenuItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepo extends JpaRepository<MenuItemEntity,Long> {
}
