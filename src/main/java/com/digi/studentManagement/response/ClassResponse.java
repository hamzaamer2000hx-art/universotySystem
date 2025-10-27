package com.digi.studentManagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassResponse {
    private Long id;

    private LocalTime startTime;
    private LocalTime endTime;
    private String location;
    private int maxCapacity;

    private Long lecturerId;
    private String lecturerName;

}
