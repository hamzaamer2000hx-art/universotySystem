package com.digi.studentManagement.controller;

import com.digi.studentManagement.request.DepartmentRequest;
import com.digi.studentManagement.response.DepartmentResponse;
import com.digi.studentManagement.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Department Management", description = "CRUD operations for managing academic departments.")
@RestController
@RequestMapping("/department")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @Operation(summary = "Create a new department")
    @ApiResponse(responseCode = "201", description = "Department created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request payload")
    @PostMapping("/")
    public ResponseEntity<DepartmentResponse> createDepartment(@RequestBody final DepartmentRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.createDepartment(request));
    }

    @Operation(summary = "Retrieve a department by its ID")
    @ApiResponse(responseCode = "200", description = "Department found and returned")
    @ApiResponse(responseCode = "404", description = "Department not found")
    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartment(@PathVariable final Long id){
        return ResponseEntity.ok(departmentService.getDepartment(id));
    }

    @Operation(summary = "Update an existing department")
    @ApiResponse(responseCode = "200", description = "Department updated successfully")
    @ApiResponse(responseCode = "404", description = "Department not found")
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponse> updateDepartment(@PathVariable final Long id , @RequestBody DepartmentRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.updateDepartment(id , request));
    }

    @Operation(summary = "Delete a department by its ID")
    @ApiResponse(responseCode = "204", description = "Department deleted successfully (No Content)")
    @ApiResponse(responseCode = "404", description = "Department not found")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable final Long id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Retrieve all departments")
    @ApiResponse(responseCode = "200", description = "List of all departments returned")
    @GetMapping()
    public ResponseEntity<List<DepartmentResponse>> allDepartments(){
        return ResponseEntity.ok(departmentService.allDepartments());
    }
}
