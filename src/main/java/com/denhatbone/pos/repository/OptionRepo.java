package com.denhatbone.pos.repository;

import com.denhatbone.pos.entity.OptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OptionRepo extends JpaRepository<OptionEntity,Long> {
}
