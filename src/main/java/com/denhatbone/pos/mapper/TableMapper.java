package com.denhatbone.pos.mapper;

import com.denhatbone.pos.dto.tableDTO.CreateTableRequest;
import com.denhatbone.pos.dto.tableDTO.TableResponse;
import com.denhatbone.pos.dto.tableDTO.UpdateTableRequest;
import com.denhatbone.pos.entity.TableEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TableMapper {
    TableResponse toResponse(TableEntity tableEntity);

    TableEntity toEntity(CreateTableRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateFromRequest(UpdateTableRequest request, @MappingTarget TableEntity entity);
}
