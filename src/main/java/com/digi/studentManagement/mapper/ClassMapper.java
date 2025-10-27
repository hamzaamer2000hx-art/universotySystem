package com.digi.studentManagement.mapper;

import com.digi.studentManagement.entity.ClassSessionEntity;
import com.digi.studentManagement.request.ClassRequest;
import com.digi.studentManagement.response.ClassResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface ClassMapper {

    ClassSessionEntity toEntity(ClassRequest request);

    @Mapping(source = "lecturer.id" , target = "lecturerId")
    @Mapping(source = "lecturer.name" , target = "lecturerName")
    ClassResponse toResponse(ClassSessionEntity classSession);

    @Mapping(target = "id" , ignore = true)
    void updateEntityFromRequest(ClassRequest request , @MappingTarget ClassSessionEntity entity);
}
