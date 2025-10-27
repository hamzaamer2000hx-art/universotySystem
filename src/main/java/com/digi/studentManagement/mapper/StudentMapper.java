package com.digi.studentManagement.mapper;

import com.digi.studentManagement.entity.StudentEntity;
import com.digi.studentManagement.request.StudentRequest;
import com.digi.studentManagement.response.StudentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentEntity toEntity(StudentRequest request);

    @Mapping(source = "department.id", target = "departmentId")
    @Mapping(source = "department.name", target = "departmentName")
    StudentResponse toResponse(StudentEntity student);

    @Mapping(target = "id" , ignore = true)
    void updateEntityFromRequest(StudentRequest request ,@MappingTarget StudentEntity entity);

}
