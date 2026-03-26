package com.denhatbone.pos.mapper;

import com.denhatbone.pos.dto.tableDTO.CreateTableRequest;
import com.denhatbone.pos.dto.tableDTO.TableResponse;
import com.denhatbone.pos.entity.TableEntity;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.assertj.core.api.Assertions.*;

class TableMapperTest {

    // Lấy instance thật do MapStruct generate
    private final TableMapper tableMapper =
            Mappers.getMapper(TableMapper.class);

    @Test
    void shouldMapRequestToEntity() {

        CreateTableRequest request = new CreateTableRequest();
        request.setName("Bàn 1");

        TableEntity entity = tableMapper.toEntity(request);

        assertThat(entity.getName()).isEqualTo("Bàn 1");
    }

    @Test
    void shouldMapEntityToResponse() {

        TableEntity entity = new TableEntity();
        entity.setId(1L);
        entity.setName("Bàn 1");

        TableResponse response = tableMapper.toResponse(entity);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("Bàn 1");
    }
}