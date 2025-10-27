package com.digi.studentManagement.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassRequest {

    @JsonFormat(pattern = "HH:mm")
    @NotNull(message = "start time is required")
    private LocalTime startTime;

    @JsonFormat(pattern = "HH:mm")
    @NotNull(message = "end time is required")
    private LocalTime endTime;
    @NotBlank(message = "Location is required")
    private String location;

    @Min(5)
    @Max(35)
    @NotNull(message = "the capacity of the class should be between 5-35 max and shouldn't be empty")
    private int maxCapacity;

    @NotNull(message = "lecturer id is required to link it with class ")
    private Long lecturerId;


}
