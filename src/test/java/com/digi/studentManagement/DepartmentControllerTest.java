package com.digi.studentManagement;

import com.digi.studentManagement.entity.DepartmentEntity;
import com.digi.studentManagement.exception.DepartmentNotFoundException;
import com.digi.studentManagement.mapper.DepartmentMapper;
import com.digi.studentManagement.repository.DepartmentRepository;
import com.digi.studentManagement.request.DepartmentRequest;
import com.digi.studentManagement.response.DepartmentResponse;
import com.digi.studentManagement.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentControllerTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private DepartmentMapper departmentMapper;

    @InjectMocks
    private DepartmentService departmentService; // The class under test

    // --- Common Mock Data ---
    private final Long DEPT_ID = 1L;
    private final String DEPT_NAME = "Math";

    private DepartmentRequest request;
    private DepartmentEntity newEntity;
    private DepartmentEntity savedEntity;
    private DepartmentResponse expectedResponse;

    @BeforeEach
    void setUp() {
        // 1. Request Setup
        request = new DepartmentRequest();
        request.setName(DEPT_NAME);

        // 2. Entity Before Save
        newEntity = new DepartmentEntity();
        newEntity.setName(DEPT_NAME);

        // 3. Entity After Save (with ID)
        savedEntity = new DepartmentEntity();
        savedEntity.setId(DEPT_ID);
        savedEntity.setName(DEPT_NAME);

        // 4. Expected Response
        expectedResponse = new DepartmentResponse();
        expectedResponse.setId(DEPT_ID);
        expectedResponse.setName(DEPT_NAME);
    }

    @Test
    void createDepartment_ShouldReturnDepartmentResponse_OnSuccess() {
        // ARRANGE
        // Mock the sequence: Request -> Entity -> Repository.save() -> Response
        when(departmentMapper.toEntity(request)).thenReturn(newEntity);
        when(departmentRepository.save(newEntity)).thenReturn(savedEntity);
        when(departmentMapper.toResponse(savedEntity)).thenReturn(expectedResponse);

        // ACT
        DepartmentResponse actualResponse = departmentService.createDepartment(request);

        // ASSERT
        assertNotNull(actualResponse, "Response should not be null.");
        assertEquals(expectedResponse.getId(), actualResponse.getId(), "IDs must match.");
        assertEquals(expectedResponse.getName(), actualResponse.getName(), "Names must match.");

        // VERIFY mocks were called correctly
        verify(departmentMapper, times(1)).toEntity(request);

// 2. Verify repository's save method was called with a DepartmentEntity (using 'any' for robustness)
        verify(departmentRepository, times(1)).save(any(DepartmentEntity.class));

// 3. Verify mapper was called with the specific saved entity object
        verify(departmentMapper, times(1)).toResponse(savedEntity);
    }


    // ------------------------------------------------
    // 2. Unit Test for getDepartment(Long id) - Success
    // ------------------------------------------------
    @Test
    void getDepartment_ShouldReturnDepartmentResponse_WhenFound() {
        // ARRANGE
        // Mock Repository: Find by ID returns the entity
        when(departmentRepository.findById(DEPT_ID)).thenReturn(Optional.of(savedEntity));

        // Mock Mapper: Entity -> Response
        when(departmentMapper.toResponse(savedEntity)).thenReturn(expectedResponse);

        // ACT
        DepartmentResponse actualResponse = departmentService.getDepartment(DEPT_ID);

        // ASSERT
        assertNotNull(actualResponse);
        assertEquals(expectedResponse.getId(), actualResponse.getId(), "IDs must match.");

        // VERIFY mocks were called correctly
        verify(departmentRepository, times(1)).findById(DEPT_ID);
        verify(departmentMapper, times(1)).toResponse(savedEntity);
    }

    // ------------------------------------------------
    // 3. Unit Test for getDepartment(Long id) - Not Found
    // ------------------------------------------------
    @Test
    void getDepartment_ShouldThrowException_WhenNotFound() {
        // ARRANGE
        final Long NON_EXISTENT_ID = 99L;
        // Mock Repository: Find by ID returns empty
        when(departmentRepository.findById(NON_EXISTENT_ID)).thenReturn(Optional.empty());

        // ACT & ASSERT
        // Verify that calling the service method throws the expected exception
        assertThrows(DepartmentNotFoundException.class, () -> {
            departmentService.getDepartment(NON_EXISTENT_ID);
        }, "Should throw DepartmentNotFoundException when the ID is not found.");

        // VERIFY that the mapper was NEVER called, as the process failed early
        verify(departmentMapper, never()).toResponse(any());
        verify(departmentRepository, times(1)).findById(NON_EXISTENT_ID);
    }
}
