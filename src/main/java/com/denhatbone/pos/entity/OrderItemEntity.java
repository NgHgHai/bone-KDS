package com.denhatbone.pos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "order_items")
public class OrderItemEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "order_id",
            insertable = false,
            updatable = false)
    private Long OrderId;
    @Column(
            name = "menu_item_id",
            insertable = false,
            updatable = false
    )
    private Long menuItemId;
    @Column(name = "name_snapshot")
    private String nameSnapshot;
    @Column(name = "price_snapshot")
    private Long priceSnapshot;
    @Column(name = "qty")
    private Integer qty;
    @Column(name = "note")
    private String note;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private OrderEntity Order;


}
