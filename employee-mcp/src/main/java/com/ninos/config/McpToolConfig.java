package com.ninos.config;

import com.ninos.tool.EmployeeTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpToolConfig {

    @Bean
    ToolCallbackProvider employeeToolCallback(EmployeeTools employeeTools){
        return MethodToolCallbackProvider.builder().toolObjects(employeeTools).build();
    }


}
