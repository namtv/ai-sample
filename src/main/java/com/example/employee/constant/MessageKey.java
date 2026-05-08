package com.example.employee.constant;

public class MessageKey {
    // API Call Messages
    public static final String API_START = "api.start";
    public static final String API_END = "api.end";
    public static final String API_ERROR = "api.error";
    
    // HTTP Method Messages
    public static final String METHOD_GET = "method.get";
    public static final String METHOD_POST = "method.post";
    public static final String METHOD_PUT = "method.put";
    public static final String METHOD_DELETE = "method.delete";
    
    // Success Messages
    public static final String CREATE_SUCCESS = "employee.create.success";
    public static final String UPDATE_SUCCESS = "employee.update.success";
    public static final String DELETE_SUCCESS = "employee.delete.success";
    
    // Validation Messages
    public static final String EMPLOYEE_NOT_FOUND = "employee.not.found";
    public static final String EMAIL_DUPLICATE = "employee.email.duplicate";
    
    private MessageKey() {
    }
}

