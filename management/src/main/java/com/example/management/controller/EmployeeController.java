package com.example.management.controller;

import com.example.management.dto.EmployeeResponse;
import com.example.management.model.Employee;
import com.example.management.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1")
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/emp")
    public ResponseEntity<List<EmployeeResponse>> getData() {
        // Add () at the end of the method call
        return ResponseEntity.ok(employeeService.getAllEmpList());  // status 200 and response body
    }


    @PostMapping("/emp")// POST API
    public String addEmp(@RequestBody Employee emp) {
        return employeeService.addEmp(emp);
    }

    @PutMapping("/emp/{id}")
    public ResponseEntity<EmployeeResponse> updateEmp(@PathVariable Long id, @RequestBody Employee emp) {
        EmployeeResponse employee = employeeService.updateEmp(id, emp);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employee);
    }

//    @DeleteMapping("/emp/{id}")
//    public ResponseEntity<String> delEmp(@PathVariable Long id) {
//        return ResponseEntity.ok(employeeService.)
//    }
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getAllEmps(@PathVariable Long id) {
        EmployeeResponse employee = employeeService.getEmp(id);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employee);
    }
}



