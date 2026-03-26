package com.denhatbone.pos.entity;

import jakarta.persistence.*;
import jdk.jfr.Name;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="sessions")
public class SessionEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "table_id", insertable = false,updatable = false)
    private Long tableId;
    @Column(name = "status",nullable = false)
    private String status;
    @Column(name = "started_at")
    private LocalDateTime startedAt;
    @Column(name = "closed_at")
    private LocalDateTime closedAt;

    @ManyToOne
    @JoinColumn(name = "table_id")
    private TableEntity table;
}
