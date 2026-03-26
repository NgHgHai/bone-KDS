package com.denhatbone.pos.dto.menuItemDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateMenuItemRequest {
    private Long categoryId;
    @NotBlank(message = "Ten mon an khong duoc de trong")
    @Size(max = 255)
    private String name;
    @NotNull(message = "gia tien khong duoc de trong")
    private Long basePrice;
    private String description;
}
