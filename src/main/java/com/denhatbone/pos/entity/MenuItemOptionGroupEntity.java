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
@Table(name = "menu_item_option_groups")
public class MenuItemOptionGroupEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "menu_item_id")
    private MenuItemEntity menuItemId;
    @ManyToOne
    @JoinColumn(name = "option_group_id")
    private OptionGroupEntity optionGroupId;



}
