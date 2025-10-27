package com.digi.studentManagement.controller;

import com.digi.studentManagement.request.StudentRequest;
import com.digi.studentManagement.response.StudentResponse;
import com.digi.studentManagement.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "Student Management", description = "Operations for managing student records and class enrollments.")
@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    @Operation(summary = "Retrieve a student by ID")
    @ApiResponse(responseCode = "200", description = "Student found and returned")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @GetMapping("/getStudent/{id}")
    public ResponseEntity<StudentResponse> getStudentById( @PathVariable final Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @Operation(summary = "Create a new student record", description = "Generates a student email and links the student to a Department.")
    @ApiResponse(responseCode = "201", description = "Student created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request or Email already in use")
    @ApiResponse(responseCode = "404", description = "Department not found")
    @PostMapping("/saveStudent")
    public ResponseEntity<StudentResponse> saveStudent(@Valid@RequestBody final StudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.saveStudent(request));
    }

    @Operation(summary = "Delete a student by ID", description = "Removes the student record permanently.")
    @ApiResponse(responseCode = "204", description = "Student deleted successfully (No Content)")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable final Long id){
         studentService.deleteStudentById(id);
         return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Retrieve all students")
    @ApiResponse(responseCode = "200", description = "List of all students returned")
    @GetMapping("/allStudents")
    public ResponseEntity<List<StudentResponse>> getAllStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @Operation(summary = "Update an existing student's details")
    @ApiResponse(responseCode = "200", description = "Student updated successfully")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@Valid@PathVariable final Long id ,
                                                         @RequestBody  final StudentRequest request ){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id , request));
    }

    @Operation(summary = "Enroll a student in a class session")
    @ApiResponse(responseCode = "200", description = "Student assigned to class successfully")
    @ApiResponse(responseCode = "404", description = "Student or Class not found")
    @PostMapping("/{studentId}/enroll/{classId}")
    public ResponseEntity<String> enrollStudentInClass(
            @PathVariable Long studentId,
            @PathVariable Long classId) {

        studentService.assignClassToStudent(studentId, classId);
        return ResponseEntity.ok("student assigned to class successfully");
    }


}
