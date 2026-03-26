package com.denhatbone.pos.mapper;

import com.denhatbone.pos.dto.menuItemDTO.CreateMenuItemRequest;
import com.denhatbone.pos.dto.menuItemDTO.MenuItemResponse;
import com.denhatbone.pos.dto.menuItemDTO.UpdateMenuItemRequest;
import com.denhatbone.pos.entity.MenuItemEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface MenuItemMapper {
//    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    MenuItemEntity toEntity(CreateMenuItemRequest request);
    MenuItemResponse toResponse(MenuItemEntity entity);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateFromRequest(UpdateMenuItemRequest request,@MappingTarget MenuItemEntity entity);
}
