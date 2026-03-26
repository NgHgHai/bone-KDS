package com.denhatbone.pos.repository;

import com.denhatbone.pos.entity.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepo extends JpaRepository<SessionEntity,Long> {
}
