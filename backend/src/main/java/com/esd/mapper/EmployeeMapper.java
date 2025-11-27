package com.esd.mapper;

import com.esd.dto.LoginResponse;
import com.esd.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    
    public LoginResponse toLoginResponse(Employee employee) {
        if (employee == null) {
            return new LoginResponse(false, "Employee not found");
        }
        
        return new LoginResponse(
            employee.getEmployeeId(),
            employee.getFirstName(),
            employee.getLastName(),
            employee.getEmail(),
            employee.getTitle(),
            employee.getDepartment(),
            true,
            "Login successful"
        );
    }
    
    public LoginResponse toLoginResponseFailed(String message) {
        return new LoginResponse(false, message);
    }
}

