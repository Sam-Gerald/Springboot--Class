package com.example.management.service;

import com.example.management.dto.AddressDTO;
import com.example.management.dto.EmployeeResponse;
import com.example.management.model.Employee;
import com.example.management.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;


    public List<EmployeeResponse> getAllEmpList() {

        return employeeRepository.findAll().stream()
                .map(this::maptoEmployeeResponse)
                .collect(Collectors.toList());


    }

    public String addEmp(Employee emp) {
        employeeRepository.save(emp);
        return "Employee is Added Successfully ...";
    }

    public EmployeeResponse updateEmp(Long id, Employee emp) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        if(employee == null){
            return null;
        }
        employee.setFirstName(emp.getFirstName());
        employee.setLastName(emp.getLastName());
        employee.setPhone(emp.getPhone());;
        employee.setEmail(emp.getEmail());
        employee.setUserRole(emp.getUserRole());
        employee.setAddress(emp.getAddress());
        employeeRepository.save(employee);
        return employeeRepository.findById(id).map(this::maptoEmployeeResponse).orElse(null);
    }

//public String updateEmp(Long id, Employee emp) {
//    for(int i = 0; i < empList.size(); i++) {
//        if(empList.get(i).getEmpid().equals(id)) {
//            empList.set(i, emp);
//            return "Updated Successfully";
//        }
//    }
//    return "Employee Id Not Present";
//}
//    Optional<Employee> isPresent =  empList.stream()
//            .filter(empItm -> empItm.getEmpid().equals(id))
//            .findFirst();
//
//    if(isPresent.isPresent()){
//        Employee empItm = isPresent.get();
//        empItm.setFirstName(emp.getFirstName());
//        empItm.setLastName(emp.getLastName());
//        return "Employee is Updated Successfully";
//    }
//
//    return "Employee is not Found !!";
//}






//    public String delEmp(Long id) {
//        for(int i = 0; i < empList.size(); i++) {
//            if(empList.get(i).getEmpid().equals(id)) {
//                empList.remove(i);
//                return "Employee Deleted Successfully";
//            }
//        }
//        return "Employee Id Not Present";
//
//    }
//





    public EmployeeResponse getEmp(Long id) {    // actual emp id
        return employeeRepository.findById(id).map(this::maptoEmployeeResponse).orElse(null);
    }


    private EmployeeResponse maptoEmployeeResponse(Employee emp){
        EmployeeResponse response = new EmployeeResponse();
        response.setEmpid(emp.getEmpid());
        response.setFirstName(emp.getFirstName());
        response.setLastName(emp.getLastName());
        response.setPhone(emp.getPhone());
        response.setEmail(emp.getEmail());
        response.setUserRole(emp.getUserRole());

        if(emp.getAddress() != null){
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setId(emp.getAddress().getId());
            addressDTO.setStreet(emp.getAddress().getStreet());
            addressDTO.setCity(emp.getAddress().getCity());
            addressDTO.setState(emp.getAddress().getState());
            addressDTO.setNation(emp.getAddress().getNation());
            addressDTO.setZipcode(emp.getAddress().getZipcode());
            response.setAddress(addressDTO); // Since address is in response and response will give us the output... hence we will mention it there
        }
        return response;
    }
}
