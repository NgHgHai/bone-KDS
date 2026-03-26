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
@Table(name = "options")
public class OptionEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "option_group_id",insertable = false,updatable = false)
    private Long optionGroupId;
    @Column(name = "name")
    private String name;
    @Column(name = "price_delta")
    private Long priceDelta;
    @Column(name = "is_available")
    private Boolean available;

    @ManyToOne
    @JoinColumn(name = "option_group_id")
    private OptionGroupEntity optionGroup;
}
