package com.denhatbone.pos.service.admin;

import com.denhatbone.pos.dto.menuItemDTO.CreateMenuItemRequest;
import com.denhatbone.pos.dto.menuItemDTO.UpdateMenuItemRequest;
import com.denhatbone.pos.dto.tableDTO.CreateTableRequest;
import com.denhatbone.pos.dto.menuItemDTO.MenuItemResponse;
import com.denhatbone.pos.dto.tableDTO.TableResponse;
import com.denhatbone.pos.dto.tableDTO.UpdateTableRequest;
import com.denhatbone.pos.entity.MenuItemEntity;
import com.denhatbone.pos.entity.TableEntity;
import com.denhatbone.pos.exception.ResourceNotFoundException;
import com.denhatbone.pos.mapper.MenuItemMapper;
import com.denhatbone.pos.mapper.TableMapper;
import com.denhatbone.pos.repository.MenuItemRepo;
import com.denhatbone.pos.repository.TableRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MenuAdminService {
    private final TableRepo tableRepo;
    private final TableMapper tableMapper;
    private final MenuItemRepo menuItemRepo;
    private final MenuItemMapper menuItemMapper;

    public TableResponse createTable(CreateTableRequest request) {
        TableEntity entity = tableMapper.toEntity(request);
        TableEntity saved = tableRepo.save(entity);
        return tableMapper.toResponse(saved);
    }

    public TableResponse updateTable(Long id, UpdateTableRequest request) {
        TableEntity entity = tableRepo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Table not found"));
        tableMapper.updateFromRequest(request,entity);
        TableEntity saved = tableRepo.save(entity);
        return tableMapper.toResponse(saved);
    }

    public MenuItemResponse createMenuItem(CreateMenuItemRequest request){
        MenuItemEntity entity = menuItemMapper.toEntity(request);
        MenuItemEntity saved = menuItemRepo.save(entity);
        return menuItemMapper.toResponse(saved);
    }

    public MenuItemResponse updateMenuItem(Long id,UpdateMenuItemRequest request){
        MenuItemEntity entity = menuItemRepo.findById(id).orElseThrow(
                ()  -> new ResourceNotFoundException("MenuItem not found"));
        menuItemMapper.updateFromRequest(request,entity);
        MenuItemEntity saved = menuItemRepo.save(entity);
        return menuItemMapper.toResponse(saved);
    }
}
