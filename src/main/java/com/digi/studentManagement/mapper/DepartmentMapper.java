package com.digi.studentManagement.mapper;

import com.digi.studentManagement.entity.DepartmentEntity;
import com.digi.studentManagement.request.DepartmentRequest;
import com.digi.studentManagement.response.DepartmentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    DepartmentEntity toEntity(DepartmentRequest request);

    DepartmentResponse toResponse(DepartmentEntity entity);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromRequest(DepartmentEntity entity, @MappingTarget DepartmentRequest request);
}
