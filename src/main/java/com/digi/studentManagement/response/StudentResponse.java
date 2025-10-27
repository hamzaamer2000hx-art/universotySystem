package com.digi.studentManagement.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class StudentResponse {
    private  Long id;
    private  String firstName;
    private String lastName;
    private  String email;
    private  String phoneNumber;
    private  int enrollmentYear;
    private Long departmentId;
    private String departmentName;

}
