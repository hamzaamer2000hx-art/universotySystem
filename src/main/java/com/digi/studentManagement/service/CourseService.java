package com.digi.studentManagement.service;

import com.digi.studentManagement.entity.CourseEntity;
import com.digi.studentManagement.exception.CourseNotFoundException;
import com.digi.studentManagement.exception.DepartmentNotFoundException;
import com.digi.studentManagement.mapper.CourseMapper;
import com.digi.studentManagement.repository.CourseRepository;
import com.digi.studentManagement.repository.DepartmentRepository;
import com.digi.studentManagement.request.CourseRequest;
import com.digi.studentManagement.response.CourseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    private final CourseMapper mapper;

    private final DepartmentRepository departmentRepository;

    public CourseResponse createCourse(final CourseRequest request) {

        final var entity = mapper.toEntity(request);

        final var department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new DepartmentNotFoundException("department not found"));

        entity.setDepartment(department);

        final var saved = courseRepository.save(entity);

        return mapper.toResponse(saved);
    }


    public CourseResponse getCourse(final Long id) {
        final var entity = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("course with id" + id + "is not exist "));

        final var saved = courseRepository.save(entity);

        return mapper.toResponse(saved);
    }


    public CourseResponse updateCourse(final Long id, final CourseRequest request) {
        final var entity = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("course with id " + id + "not exist"));

        mapper.updateEntityFromRequest(request, entity);

        final var saved = courseRepository.save(entity);

        return mapper.toResponse(saved);
    }

    public void deleteCourse(Long id) {
        final var entity = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("course with id" + id + " not found"));

        courseRepository.delete(entity);

    }

    public List<CourseResponse> allCourses() {
        List<CourseEntity> courses = courseRepository.findAll();

        return courses.stream()
                .map(mapper::toResponse).toList();
    }
}
