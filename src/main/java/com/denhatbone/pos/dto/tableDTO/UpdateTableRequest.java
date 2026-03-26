package com.denhatbone.pos.dto.tableDTO;

import jakarta.annotation.Nullable;
import lombok.Data;

@Data
public class UpdateTableRequest {
    private String name;
    private String status;
}
