package com.digi.studentManagement.controller;


import com.digi.studentManagement.request.CourseRequest;
import com.digi.studentManagement.response.CourseResponse;
import com.digi.studentManagement.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Course management" , description = " operations for creating , retrieving , updating , and deleting courses")
@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @Operation(summary = "create a new course")
    @ApiResponse(responseCode = "201" , description = "course created successfully" )
    @ApiResponse(responseCode = "400" , description = "invalid request payload ")
    @PostMapping("/createCourse")
    public ResponseEntity<CourseResponse> createCourse(@RequestBody final CourseRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.createCourse(request));
    }

    @Operation(summary = "retrieve a course by id")
    @ApiResponse(responseCode = "200" , description = "course found and returned ")
    @ApiResponse(responseCode = "404" , description = "course not found ")
    @GetMapping("/getCourse/{id}")
    public ResponseEntity<CourseResponse> getCourse(@PathVariable final Long id){
        return ResponseEntity.ok(courseService.getCourse(id));
    }

    @Operation(summary = "update an existing course")
    @ApiResponse(responseCode = "200" , description = "course update successfully")
    @ApiResponse(responseCode = "404" , description = "course not found ")
    @PutMapping("/updateCourse/{id}")
    public ResponseEntity<CourseResponse> updateCourse(@PathVariable final Long id , @RequestBody CourseRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(courseService.updateCourse(id , request));
    }

    @Operation(summary = "Delete a course by its ID")
    @ApiResponse(responseCode = "204", description = "Course deleted successfully (No Content)")
    @ApiResponse(responseCode = "404", description = "Course not found")
    @DeleteMapping("/deleteCourse/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable final Long id){
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
    @Operation(summary = "Retrieve all courses")
    @ApiResponse(responseCode = "200", description = "List of all courses returned")
    @GetMapping("/allCourses")
    public ResponseEntity<List<CourseResponse>> allCourses(){
        return ResponseEntity.ok(courseService.allCourses());
    }
}
