package com.denhatbone.pos.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "order_item_options")
public class OrderItemOptionEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "order_item_id",insertable = false,updatable = false)
    private Long orderItemId;
    @Column(name = "option_id")
    private Long optionId;
    @Column(name = "name_snapshot")
    private String nameSnapshot;
    @Column(name = "price_delta_snapshot")
    private Long priceDeltaSnapshot;

    @ManyToOne
    @JoinColumn(name = "order_item_id")
    private OrderItemEntity orderItem;
}
