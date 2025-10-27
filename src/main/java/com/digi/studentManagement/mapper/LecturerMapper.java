package com.digi.studentManagement.mapper;

import com.digi.studentManagement.entity.LecturerEntity;
import com.digi.studentManagement.request.LecturerRequest;
import com.digi.studentManagement.response.LecturerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LecturerMapper {

    LecturerEntity toEntity(LecturerRequest request);

    @Mapping(source = "department.id" , target = "departmentId")
    @Mapping(source = "department.name" , target = "departmentName")
    LecturerResponse toResponse(LecturerEntity lecturer);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromRequest(LecturerRequest request, @MappingTarget LecturerEntity entity);
}
