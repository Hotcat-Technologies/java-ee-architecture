package lk.acpt.demoee.service;

import lk.acpt.demoee.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto saveEmployee(EmployeeDto employeeDto);
    boolean deleteEmployee(String nic);
    EmployeeDto updateEmployee(EmployeeDto employeeDto);
    List<EmployeeDto> getAllEmployee();
    EmployeeDto searchEmployee(String nic);
}
