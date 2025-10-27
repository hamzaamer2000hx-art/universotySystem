package com.digi.studentManagement.controller;


import com.digi.studentManagement.request.LecturerRequest;
import com.digi.studentManagement.response.LecturerResponse;
import com.digi.studentManagement.service.LecturerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Lecturer Management", description = "CRUD operations for managing university lecturers.")
@RestController
@RequestMapping("/lecturer")
@RequiredArgsConstructor
public class LecturerController {

    private final LecturerService lecturerService;

    @Operation(summary = "Create a new lecturer record", description = "Creates a lecturer and links them to a Department.")
    @ApiResponse(responseCode = "201", description = "Lecturer created successfully")
    @ApiResponse(responseCode = "404", description = "Department not found")
    @PostMapping("/createLecturer")
    public ResponseEntity<LecturerResponse> createLecturer(@RequestBody final LecturerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lecturerService.createLecturer(request));
    }

    @Operation(summary = "Retrieve a lecturer by ID")
    @ApiResponse(responseCode = "200", description = "Lecturer found and returned")
    @ApiResponse(responseCode = "404", description = "Lecturer not found")
    @GetMapping("/getLecturer/{id}")
    public ResponseEntity<LecturerResponse> getLecturer(@PathVariable final Long id) {
        return ResponseEntity.ok(lecturerService.getLecturer(id));
    }

    @Operation(summary = "Update an existing lecturer's details")
    @ApiResponse(responseCode = "200", description = "Lecturer updated successfully")
    @ApiResponse(responseCode = "404", description = "Lecturer not found")
    @PutMapping("/updateLecturer/{id}")
    public ResponseEntity<LecturerResponse> updateLecturer(@PathVariable final Long id, @RequestBody LecturerRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(lecturerService.updateLecturer(id, request));
    }

    @Operation(summary = "Delete a lecturer by ID")
    @ApiResponse(responseCode = "204", description = "Lecturer deleted successfully (No Content)")
    @ApiResponse(responseCode = "404", description = "Lecturer not found")
    @DeleteMapping("/deleteLecturer/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable final Long id) {
        lecturerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Retrieve all lecturers")
    @ApiResponse(responseCode = "200", description = "List of all lecturers returned")
    @GetMapping("/allLecturers")
    public ResponseEntity<List<LecturerResponse>> allLecturers() {
        return ResponseEntity.ok(lecturerService.allLecturer());
    }
}
