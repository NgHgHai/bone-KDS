package com.denhatbone.pos.dto.tableDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateTableRequest {
    @NotBlank(message = "Ten ban khong duoc de trong")
    @Size(max = 20, message = "khong duoc qua 50 ki tu")
    private String name;
}
