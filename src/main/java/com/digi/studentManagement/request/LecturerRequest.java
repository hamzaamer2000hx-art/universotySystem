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
public class LecturerRequest {
    @NotBlank(message = "the name of the lecturer is required")
    private  String name;

    @NotNull(message = "department id is required  to link lecturer")
    @JsonProperty("departmentId")
    private Long departmentId;

}
