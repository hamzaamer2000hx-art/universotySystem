package com.digi.studentManagement.service;

import com.digi.studentManagement.entity.DepartmentEntity;
import com.digi.studentManagement.exception.DepartmentNotFoundException;
import com.digi.studentManagement.mapper.DepartmentMapper;
import com.digi.studentManagement.repository.DepartmentRepository;
import com.digi.studentManagement.request.DepartmentRequest;
import com.digi.studentManagement.response.DepartmentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    private final DepartmentMapper departmentMapper;

    /**
     * create and save a new department based in the provided request
     * maps a departmentRequest to a DepartmentEntity
     * @param request a {@link DepartmentRequest} containing department details
     * @return a {@link DepartmentResponse} representing the created department
     */
    public DepartmentResponse createDepartment(final DepartmentRequest request) {
        final var entity = departmentMapper.toEntity(request);

        final var saved = departmentRepository.save(entity);

        return departmentMapper.toResponse(saved);
    }

    /**
     * retrieve the details of the department by their unique identifier
     * @param id the unique identifier for the department
     * @return a {@link DepartmentResponse} that holds the details of the department
     */
    public DepartmentResponse getDepartment(Long id) {
        final var entity = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("department not found"));

        return departmentMapper.toResponse(entity);
    }

    /**
     * update the details of an existing department based on their unique id
     * @param id the unique identifier for the department to be updated
     * @param request the department request containing the updated department details
     * @return a {@link DepartmentResponse} the new department that was updated
     */
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {
        final var entity = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("department not found"));
        departmentMapper.updateEntityFromRequest(entity, request);

        final var saved = departmentRepository.save(entity);

        return departmentMapper.toResponse(saved);
    }


    /**
     * delete an existing department by the unique identifier
     * @param id the unique identifier for the department
     */
    public void deleteDepartment(Long id) {
       final var entity = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("this id " + id + "is not exist"));
        departmentRepository.delete(entity);
    }

    /**
     * a list of {@link DepartmentResponse} retrieve a list of all the department exist in the system
     * @return a list of {@link DepartmentResponse} containing details of all departments
     */
    public List<DepartmentResponse> allDepartments() {
        List<DepartmentEntity> departments = departmentRepository.findAll();
        return departments.stream()
                .map(departmentMapper::toResponse).toList();

    }
}
