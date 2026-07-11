package com.ninos.tool;

import com.ninos.client.EmployeeApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Component
public class EmployeeTools {

    private final EmployeeApiClient employeeApiClient;

    @Tool(name="get_all_employees",description = "Get All Employees From the company")
    public List<Map<String, Object>> getAllEmployees() {
        System.out.println("Ninoos Get All Employee From the company");
        return employeeApiClient.getAllEmployee();
    }

    @Tool(name = "get_employee_by_id",description = "Get Employee details by employee ID")
    public List<Map<String, Object>> getEmployeeById(Long employeeId) {
        return employeeApiClient.getEmployeeById(employeeId);
    }

    @Tool(name = "get_employee_by_department",description = "Get Employee by Department name")
    public List<Map<String, Object>> getEmployeeByDepartment(String department) {
        return employeeApiClient.getEmployeeByDepartment(department);
    }



}
