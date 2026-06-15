package com.employee.management.dto;

import com.employee.management.Model.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponse {
//    private Long reg;
    private String firstname;
    private String lastname;
//    private String phone;
    private String email;
//    private UserRole role;
//    private AddressDTO address;
}
