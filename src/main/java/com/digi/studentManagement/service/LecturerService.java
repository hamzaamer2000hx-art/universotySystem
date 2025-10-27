package com.digi.studentManagement.service;

import com.digi.studentManagement.entity.LecturerEntity;
import com.digi.studentManagement.exception.DepartmentNotFoundException;
import com.digi.studentManagement.exception.LecturerNotFoundException;
import com.digi.studentManagement.mapper.LecturerMapper;
import com.digi.studentManagement.repository.DepartmentRepository;
import com.digi.studentManagement.repository.LecturerRepository;
import com.digi.studentManagement.request.LecturerRequest;
import com.digi.studentManagement.response.LecturerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LecturerService {

    private final LecturerRepository repository;

    private final LecturerMapper mapper;
    private final DepartmentRepository deptRepo;

    /**
     *  create and save a new lecturer based on the lecturer request data.
     *  maps the lecturer request to the LecturerEntity
     *  fetch the associated department using the id from the lecturerRequest
     *  Establish a relationship by adding the department id to the LecturerEntity
     * @param request the {@link LecturerRequest} containing the lecturer's details and the required department id
     * @return a {@link LecturerResponse} representing the newly created lecturer
     * @throws DepartmentNotFoundException if the department id is not exist
     */
    public LecturerResponse createLecturer(final LecturerRequest request) {
        final var entity = mapper.toEntity(request);

        final var department = deptRepo.findById(request.getDepartmentId())
                .orElseThrow(() -> new DepartmentNotFoundException("department not found"));

        entity.setDepartment(department);

        final var saved = repository.save(entity);

        return mapper.toResponse(saved);
    }

    /**
     * retrieve a lecturer details by their unique id
     * @param id the unique identifier for the lecturer
     * @return a {@link LecturerResponse} containing the lecturer details by id
     */

    public LecturerResponse getLecturer(final Long id) {
        final var entity = repository.findById(id)
                .orElseThrow(() -> new LecturerNotFoundException("lecturer with id" + id + "not found"));


        return mapper.toResponse(entity);
    }

    /**
     * update the details of an existing lecturer identified by their id
     * @param id the unique identifier for the lecturer to be updated
     * @param request the lecturer request containing the updated lecturer details
     * @return A {@link LecturerResponse} containing the details of the lecturer after update
     */
    public LecturerResponse updateLecturer(final Long id, final LecturerRequest request) {
        final var entity = repository.findById(id)
                .orElseThrow(() -> new LecturerNotFoundException("lecturer with id " + id + "not found"));

        mapper.updateEntityFromRequest(request, entity);

        final var saved = repository.save(entity);

        return mapper.toResponse(saved);
    }

    /**
     * delete the information of the lecturer by their identifier
     * @param id is the unique identifier that holds the details for the lecturer
     */
    public void deleteById(Long id) {
        final var entity = repository.findById(id)
                .orElseThrow(() -> new LecturerNotFoundException("lecturer with this id" + id + "is not exist"));

        repository.delete(entity);
    }

    /**
     * a List of {@link LecturerResponse} to show all the details of the lecturer in the system
     * @return a list of LecturerResponse containing all the details of the lecturer
     */
    public List<LecturerResponse> allLecturer() {
        List<LecturerEntity> lecturers = repository.findAll();
        return lecturers.stream()
                .map(mapper::toResponse)
                .toList();

    }
}
