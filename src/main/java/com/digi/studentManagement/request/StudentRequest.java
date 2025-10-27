package com.digi.studentManagement.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequest {
    @NotBlank(message = "firstName is required.")
    @JsonProperty("firstName")
    private String firstName;

    @NotBlank(message = "lastName is Required")
    @JsonProperty("lastName")
    private String lastName;

    @NotNull(message = "must provide a valid phoneNumber")
    @Pattern(regexp = "^07[789]\\d{7}$", message = "provide a jordanian phone number")
    private String phoneNumber;

    @Min(value = 2000, message = "Enrollment year must be after 2000")
    private int enrollmentYear;

    @NotNull(message = "Department id is required to link the student . ")
    @JsonProperty("departmentId")
    private Long departmentId;
}
