package com.example.spring.employee_application.service;

import com.example.spring.employee_application.repository.EmployeeRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

@Service
public class EmployeeSecurityService {

    private final EmployeeRepository employeeRepository;

    public EmployeeSecurityService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
    }

    public boolean hasAccessToEmployee(Long employeeId, Authentication authentication) {
        // ADMIN has access to all
        if (isAdmin(authentication)) {
            return true;
        }

        // USER has access to view all employees but with limited data
        // For specific employee access, we could add more logic here
        return authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_USER"));
    }

    public boolean canModifyEmployee(Authentication authentication) {
        return isAdmin(authentication);
    }
}
