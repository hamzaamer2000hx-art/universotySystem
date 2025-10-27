package com.digi.studentManagement.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseRequest {

    @NotBlank(message = "code is required")
    private String code;

    @NotBlank(message = "title is required")
    private String title;
    @NotNull(message = "departmentId is required to line with the course")
    @JsonProperty("departmentId")
    private Long departmentId;

}
