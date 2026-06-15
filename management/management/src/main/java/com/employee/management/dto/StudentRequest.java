package com.employee.management.dto;

import com.employee.management.Model.Address;
import com.employee.management.Model.UserRole;
import lombok.Data;

@Data
public class StudentRequest {
    private Long reg;
    private String fname;
    private String lname;
    private String phone;
    private String email;
    private UserRole userRole;
    private AddressDTO address;
}
