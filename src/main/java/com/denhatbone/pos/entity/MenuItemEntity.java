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
@Table(name = "menu_items")
public class MenuItemEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "category_id",insertable = false,updatable = false)
    private Long categoryId;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "base_price")
    private Long basePrice;
    @Column(name = "display_order", nullable = false)
    private Integer displayOrder = 0;
    @Column(name = "is_Active")
    private boolean active = true;
    @Column(name = "is_available")
    private boolean available = true;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private MenuCategoryEntity menuCategory;

}
