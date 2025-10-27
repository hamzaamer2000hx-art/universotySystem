package com.digi.studentManagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LecturerResponse {
    private  Long id;
    private  String name;

    private Long departmentId;
    private String departmentName;

}
