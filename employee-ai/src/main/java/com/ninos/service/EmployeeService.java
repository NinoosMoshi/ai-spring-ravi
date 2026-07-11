package com.ninos.service;

import com.ninos.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    List<Employee> getEmployeeByDepartment(String department);
    void deleteEmployeeById(Long id);

}
