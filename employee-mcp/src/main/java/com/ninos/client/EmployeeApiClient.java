package com.ninos.client;

import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class EmployeeApiClient {

    private final RestClient restClient;

    public List<Map<String, Object>> getAllEmployee() {
        return restClient.get()
                .uri("http://localhost:8081/employees")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }


    public Map<String, Object> getEmployeeById(Long employeeId) {
        return restClient.get()
                .uri("http://localhost:8081/employees/{employeeId}", employeeId)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {
                });
    }

    public List<Map<String, Object>> getEmployeeByDepartment(String department) {
        return restClient.get()
                .uri("http://localhost:8081/employees/department/{department}", department)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }


}
