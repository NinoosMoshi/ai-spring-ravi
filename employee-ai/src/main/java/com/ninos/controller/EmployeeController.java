package com.ninos.controller;

import com.ninos.entity.Employee;
import com.ninos.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;


   @PostMapping
   public Employee createEmployee(@RequestBody Employee employee) {
       return employeeService.createEmployee(employee);
   }

    @GetMapping
   public List<Employee> getAllEmployees(){
       return employeeService.getAllEmployees();
   }

    @GetMapping("/{employeeId}")
    public Employee getEmployeeById(@PathVariable Long employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }

    @GetMapping("/department/{department}")
    List<Employee> getEmployeeByDepartment(@PathVariable String department){

        return employeeService.getEmployeeByDepartment(department);
    }


    @DeleteMapping("/{employeeId}")
    public void deleteEmployeeById(@PathVariable Long employeeId){
        employeeService.deleteEmployeeById(employeeId);
    }



}
