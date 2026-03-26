package com.denhatbone.pos.dto.menuItemDTO;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateMenuItemRequest {
    private Long categoryId;
    @Size(max = 255)
    private String name;
    @Size(max = 255)
    private String description;
    private Long basePrice;
    private Integer displayOrder;
    private Boolean active;
    private Boolean available;
}
