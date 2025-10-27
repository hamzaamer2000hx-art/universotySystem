package com.digi.studentManagement.service;

import com.digi.studentManagement.entity.ClassSessionEntity;
import com.digi.studentManagement.exception.ClassSessionConflictException;
import com.digi.studentManagement.exception.CourseNotFoundException;
import com.digi.studentManagement.exception.LecturerNotFoundException;
import com.digi.studentManagement.exception.ClassNotFoundException;
import com.digi.studentManagement.mapper.ClassMapper;
import com.digi.studentManagement.repository.ClassRepository;
import com.digi.studentManagement.repository.CourseRepository;
import com.digi.studentManagement.repository.LecturerRepository;
import com.digi.studentManagement.request.ClassRequest;
import com.digi.studentManagement.response.ClassResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassService {

    private final ClassRepository classRepository;

    private final CourseRepository courseRepository;

    private final ClassMapper mapper;

    private final LecturerRepository lecturerRepository;

    public ClassResponse getClassById(final Long id) {
        final var entity = classRepository.findById(id)
                .orElseThrow(() -> new ClassNotFoundException("class with this id " + id + "is not exist"));


        return mapper.toResponse(entity);
    }

    @Transactional
    public ClassResponse createClass(ClassRequest request) {
        final var entity = mapper.toEntity(request);

        final var conflict = classRepository.findConflictingSessionsWithLock(
                entity.getLocation(),
                entity.getStartTime(),
                entity.getEndTime()
        );
        if (!conflict.isEmpty()) {
            throw new ClassSessionConflictException("Another classSession is exist at this location at this time");
        }

        final var lecturer = lecturerRepository.findById(request.getLecturerId())
                .orElseThrow(() -> new LecturerNotFoundException("Lecturer id is not exist"));

        entity.setLecturer(lecturer);

        final var saved = classRepository.save(entity);

        return mapper.toResponse(saved);
    }


    public ClassResponse updateClass(ClassRequest request, Long id) {
        final var entity = classRepository.findById(id)
                .orElseThrow(() -> new ClassNotFoundException("class with this id " + id + "is never created"));

        mapper.updateEntityFromRequest(request, entity);

        final var updatedEntity = classRepository.save(entity);

        return mapper.toResponse(updatedEntity);

    }


    public void deleteClassById(Long id) {
        final var entity = classRepository.findById(id)
                .orElseThrow(() -> new ClassNotFoundException("this id " + id + "is not found"));
        classRepository.delete(entity);
    }

    public List<ClassResponse> allClasses() {
        List<ClassSessionEntity> classSessions = classRepository.findAll();

        return classSessions.stream().map(mapper::toResponse).toList();
    }

    public void assignCourseToClass(Long classId, Long courseId) {
        final var session = classRepository.findById(classId)
                .orElseThrow(() -> new ClassNotFoundException("CLASS NOT FOUND"));

        final var course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("COURSE NOT FOUND "));

        if (!session.getCourses().contains(course)) {
            session.getCourses().add(course);


            course.getClassSession().add(session);

            classRepository.save(session);
        }
    }


}
