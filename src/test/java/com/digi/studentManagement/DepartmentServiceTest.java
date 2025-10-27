package com.digi.studentManagement;

import com.digi.studentManagement.entity.DepartmentEntity;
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
import static org.junit.jupiter.api.Assertions.assertEquals;


import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {

    private DepartmentRepository departmentRepository;

    @Mock
    private DepartmentMapper departmentMapper;

    @InjectMocks
    private DepartmentService departmentService;

    // --- Data Setup ---
    private DepartmentRequest departmentRequest;
    private DepartmentEntity newDepartmentEntity;
    private DepartmentEntity savedDepartmentEntity;
    private DepartmentResponse expectedResponse;

    @BeforeEach
    void setUp() {
        final String deptName = "Computer Science";
        final Long deptId = 5L;

        // 1. Request Data
        // Request only contains 'name'
        departmentRequest = new DepartmentRequest();
        departmentRequest.setName(deptName);

        // 2. Entity Data (before save)
        // Entity only contains 'name' (relationships should be ignored)
        newDepartmentEntity = new DepartmentEntity();
        newDepartmentEntity.setName(deptName);
        // NOTE: No need to initialize the relationship collections here.

        // 3. Saved Entity Data (after save, with ID and Name)
        savedDepartmentEntity = new DepartmentEntity();
        savedDepartmentEntity.setId(deptId);
        savedDepartmentEntity.setName(deptName);
        // NOTE: Relationships are ignored here as well.

        // 4. Response Data
        expectedResponse = new DepartmentResponse();
        expectedResponse.setId(deptId);
        expectedResponse.setName(deptName);
    }

    // ------------------------------------------
    // TEST CASE: Successful Department Creation
    // ------------------------------------------
    @Test
    void createDepartment_ShouldReturnDepartmentResponse_OnSuccess() {
        // Arrange
        // 1. Mock Mapper: Request -> Entity
        when(departmentMapper.toEntity(departmentRequest)).thenReturn(newDepartmentEntity);

        // 2. Mock Repository: Save Entity (returns the entity with generated ID)
        when(departmentRepository.save(newDepartmentEntity)).thenReturn(savedDepartmentEntity);

        // 3. Mock Mapper: Entity -> Response
        when(departmentMapper.toResponse(savedDepartmentEntity)).thenReturn(expectedResponse);

        // Act
        DepartmentResponse actualResponse = departmentService.createDepartment(departmentRequest);

        // Assert
        assertNotNull(actualResponse, "The response should not be null.");
        assertEquals(expectedResponse.getId(), actualResponse.getId(), "The ID should match the saved entity's ID.");
        assertEquals(expectedResponse.getName(), actualResponse.getName(), "The name should be correctly mapped.");
        // Verify that the critical steps occurred exactly once
        verify(departmentMapper, times(1)).toEntity(departmentRequest);
        verify(departmentRepository, times(1)).save(newDepartmentEntity);
        verify(departmentMapper, times(1)).toResponse(savedDepartmentEntity);
    }

}
