package com.example.management.dto;

import com.example.management.model.UserRole;
import lombok.Data;
// Here we will have the data Which is only allowed to change

@Data

public class EmployeeRequest {
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private UserRole userRole;
    private AddressDTO address;
}
