package com.digi.studentManagement.mapper;

import com.digi.studentManagement.entity.CourseEntity;
import com.digi.studentManagement.request.CourseRequest;
import com.digi.studentManagement.response.CourseResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseEntity toEntity(CourseRequest request);

    @Mapping(source = "department.id" , target = "departmentId")
    @Mapping(source = "department.name" , target = "departmentName")
    CourseResponse toResponse(CourseEntity course);

    @Mapping(target = "code" , ignore = true)
    void updateEntityFromRequest(CourseRequest request , @MappingTarget CourseEntity entity);


}
