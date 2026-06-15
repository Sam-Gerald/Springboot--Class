package com.example.management.dto;


import com.example.management.model.Employee;
import com.example.management.model.UserRole;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"empid","firstName","lastName","phone","email","userRole", "address"})
public class EmployeeResponse {
    private Long empid;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private UserRole userRole;
    private AddressDTO address;
}
