package com.digi.studentManagement.controller;

import com.digi.studentManagement.request.ClassRequest;
import com.digi.studentManagement.response.ClassResponse;
import com.digi.studentManagement.service.ClassService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "class management" , description = "operations for managing classSessions and their related courses")
@RestController
@RequestMapping("/class")
@RequiredArgsConstructor
public class ClassController {

    private final ClassService classService;


    @Operation(summary = "Retrieve a ClassSession by Id ")
    @ApiResponse(responseCode = "200" , description = "classSession found and returned")
    @ApiResponse(responseCode = "404" , description = "classSession not found ")
    @GetMapping("/getClass/{id}")
    public ResponseEntity<ClassResponse> getClassById(@PathVariable final Long id) {
        return ResponseEntity.ok(classService.getClassById(id));
    }

    @Operation(summary = "create and save a new ClassSession " )
    @ApiResponse(responseCode = "201" , description = "classSession successfully created ")

    @PostMapping("/createClass")
    public ResponseEntity<ClassResponse> createClass(@RequestBody final ClassRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(classService.createClass(request));
    }

    @Operation(summary = "update an existing classSession ")
    @ApiResponse(responseCode = "200" , description = "classSession updated successfully")
    @ApiResponse(responseCode = "404" , description = "classSession id not found ")
    @PutMapping("/updateClass/{id}")
    public ResponseEntity<ClassResponse> updateClass(@RequestBody final ClassRequest request, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(classService.updateClass(request, id));
    }


    @Operation(summary = "delete classSession by id ")
    @ApiResponse(responseCode = "204" , description = "classSession deleted (noContent)")
    @ApiResponse(responseCode = "404", description = "classSession  not found ")
    @DeleteMapping("/DeleteClassById/{id}")
    public ResponseEntity<String> deleteClassById(@PathVariable final Long id) {
        classService.deleteClassById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "retrieve all classSessions")
    @ApiResponse(responseCode = "200" , description = "a list of all class sessions returned")
    @GetMapping("/allClasses")
    public ResponseEntity<List<ClassResponse>> allClasses() {
        return ResponseEntity.ok(classService.allClasses());
    }

    @Operation(summary = "assign course to class session ")
    @PostMapping("/{classId}/assign-course/{courseId}")
    public ResponseEntity<String> assignCourseToClass(
            @PathVariable Long classId,
            @PathVariable Long courseId) {

        classService.assignCourseToClass(classId, courseId);
        return ResponseEntity.ok("Course assigned successfully");
    }


}
