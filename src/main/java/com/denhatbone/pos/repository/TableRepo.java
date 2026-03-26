package com.denhatbone.pos.repository;

import com.denhatbone.pos.entity.TableEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TableRepo extends JpaRepository<TableEntity,Long> {
}
