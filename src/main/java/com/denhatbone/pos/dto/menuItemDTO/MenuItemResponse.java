package com.denhatbone.pos.dto.menuItemDTO;

import lombok.Data;

@Data
public class MenuItemResponse {
    private Long id;
    private Long categoryId;
    private String name;
    private Long basePrice;
    private Integer displayOrder;
    private Boolean active;
    private Boolean available;
    private String description;
}
