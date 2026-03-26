package com.denhatbone.pos.service.admin;

import com.denhatbone.pos.dto.tableDTO.CreateTableRequest;
import com.denhatbone.pos.dto.tableDTO.TableResponse;
import com.denhatbone.pos.entity.TableEntity;
import com.denhatbone.pos.mapper.TableMapper;
import com.denhatbone.pos.repository.TableRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class MenuAdminServiceTest {

    @Mock
    private TableRepo tableRepo;

    @Mock
    private TableMapper tableMapper;

    @InjectMocks
    private MenuAdminService menuAdminService;

    @Test
    void create_shouldReturnTableResponse() {

        // Given
        CreateTableRequest request = new CreateTableRequest();
        request.setName("Bàn 1");

        TableEntity entity = new TableEntity();
        entity.setName("Bàn 1");

        TableEntity savedEntity = new TableEntity();
        savedEntity.setId(1L);
        savedEntity.setName("Bàn 1");

        TableResponse response = new TableResponse();
        response.setId(1L);
        response.setName("Bàn 1");

        when(tableMapper.toEntity(request)).thenReturn(entity);
        when(tableRepo.save(entity)).thenReturn(savedEntity);
        when(tableMapper.toResponse(savedEntity)).thenReturn(response);

        // When
        TableResponse result = menuAdminService.createTable(request);

        // Then
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Bàn 1");

        verify(tableRepo, times(1)).save(entity);
    }
}