package com.ninos.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class ChatService {

    private static final Logger log = LoggerFactory.getLogger(ChatService.class);

    private static final String SYSTEM_PROMPT = """
            you are an employee management assistant with access to live employee data via tools.
            
            you must call the appropriate tool before answering any question about employees.
            never invent employee names, IDs, departments, or salaries.
            
            Available tools:
            - get_all_employees (or get-all-employees) - list all employees
            - get_employee_by_id (or get-employee-by-id) - one employee by numeric id
            - get_employees_by_department (or get-employees-by-department) - filter by department
            
            after receiving tool results, summarize the data clearly for the user.
            if the tool returns an empty list, say no employees were found.
            """;


    private final ChatClient chatClient;
    private final SyncMcpToolCallbackProvider toolCallbackProvider;

    public ChatService(ChatClient chatClient, SyncMcpToolCallbackProvider toolCallbackProvider) {
        this.chatClient = chatClient;
        this.toolCallbackProvider = toolCallbackProvider;

        ToolCallback[] tools = toolCallbackProvider.getToolCallbacks();
        log.info("MCP tools loaded: {}", Arrays.stream(tools).map(t -> t.getToolDefinition().name()));
        if(tools.length == 0) {
            log.warn("No MCP tools loaded.start MCP server on :8082, then restart this app.");
        }
    }

    public String chat(String message) {
        log.info("User message: {}", message);
        try {
            return chatClient.prompt()
                    .system(SYSTEM_PROMPT)
                    .user(message)
                    .tools(toolCallbackProvider.getToolCallbacks())
                    .call()
                    .content();
        } catch (Exception e) {
            log.error("Chat request failed: {}", message, e);
            return "Request failed: " + e.getMessage() + ". Ensure Ollama is running with a tool-capable model (e.g. llama3.1:8b)";
        }


    }


}
