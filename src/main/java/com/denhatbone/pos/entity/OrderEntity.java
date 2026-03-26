package com.denhatbone.pos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "orders")
public class OrderEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "session_id", insertable = false,updatable = false)
    private Long sessionId;
    @Column(nullable = false)
    private String status;//status IN ('OPEN', 'PAID', 'CANCELLED'))
    @Column(name = "total_amount", nullable = false)
    private Long totalAmount;
    @Column(name = "note")
    private String note;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private SessionEntity session;


}
