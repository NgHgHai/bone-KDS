package com.denhatbone.pos.repository;

import com.denhatbone.pos.entity.MenuCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuCategoryRepo extends JpaRepository<MenuCategoryEntity,Long> {
}
