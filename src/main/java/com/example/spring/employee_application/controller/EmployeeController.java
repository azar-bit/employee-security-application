package com.example.spring.employee_application.controller;

import com.example.spring.employee_application.model.Employee;
import com.example.spring.employee_application.repository.EmployeeRepository;
import com.example.spring.employee_application.service.EmployeeSecurityService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final EmployeeSecurityService employeeSecurityService;

    public EmployeeController(EmployeeRepository employeeRepository, EmployeeSecurityService employeeSecurityService) {
        this.employeeRepository = employeeRepository;
        this.employeeSecurityService = employeeSecurityService;
    }

    // Public endpoint for testing - no authentication required
    @GetMapping("/public/health")
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "message", "Employee Application is running",
            "timestamp", System.currentTimeMillis()
        ));
    }

    // Logout endpoint - accessible to authenticated users
    @PostMapping("/logout")
    public ResponseEntity<?> logout(Authentication authentication) {
        // Log the logout event with user details
        System.out.println("User logged out: " + authentication.getName() +
                          ", Role: " + authentication.getAuthorities() +
                          ", Timestamp: " + System.currentTimeMillis());

        return ResponseEntity.ok(Map.of(
            "message", "Logged out successfully",
            "user", authentication.getName(),
            "role", authentication.getAuthorities().toString(),
            "timestamp", System.currentTimeMillis()
        ));
    }

    // USER role endpoints - Can view all employees but with limited data
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getEmployees(Authentication authentication) {
        List<Employee> employees = employeeRepository.findAll();

        List<Map<String, String>> employeeMaps = employees.stream()
            .map(emp -> {
                Map<String, String> map = new HashMap<>();
                map.put("id", emp.getId().toString());
                map.put("name", emp.getName());
                map.put("position", emp.getPosition());
                map.put("department", emp.getDepartment());
                // USER can see salary but not SSN
                map.put("salary", emp.getSalary());
                return map;
            })
            .collect(Collectors.toList());

        return ResponseEntity.ok(Map.ofEntries(
            Map.entry("user", authentication.getName()),
            Map.entry("role", authentication.getAuthorities().toString()),
            Map.entry("message", "USER access - showing employee list with limited data"),
            Map.entry("employees", employeeMaps)
        ));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id, Authentication authentication) {
        Optional<Employee> employeeOpt = employeeRepository.findById(id);

        if (employeeOpt.isPresent()) {
            Employee employee = employeeOpt.get();
            Map<String, Object> employeeMap = Map.of(
                "id", employee.getId().toString(),
                "name", employee.getName(),
                "position", employee.getPosition(),
                "department", employee.getDepartment(),
                "salary", employee.getSalary()
            );

            return ResponseEntity.ok(Map.ofEntries(
                Map.entry("user", authentication.getName()),
                Map.entry("role", authentication.getAuthorities().toString()),
                Map.entry("employee", employeeMap)
            ));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ADMIN role endpoints
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createEmployee(@RequestBody Map<String, String> newEmployee, Authentication authentication) {
        Employee employee = new Employee();
        employee.setName(newEmployee.get("name"));
        employee.setPosition(newEmployee.get("position"));
        employee.setDepartment(newEmployee.get("department"));
        employee.setSalary(newEmployee.get("salary"));
        employee.setSsn(newEmployee.get("ssn"));

        Employee savedEmployee = employeeRepository.save(employee);

        Map<String, Object> employeeMap = Map.of(
            "id", savedEmployee.getId().toString(),
            "name", savedEmployee.getName(),
            "position", savedEmployee.getPosition(),
            "department", savedEmployee.getDepartment(),
            "salary", savedEmployee.getSalary()
        );

        return ResponseEntity.ok(Map.ofEntries(
            Map.entry("user", authentication.getName()),
            Map.entry("role", authentication.getAuthorities().toString()),
            Map.entry("message", "Employee created successfully"),
            Map.entry("employee", employeeMap)
        ));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Map<String, String> updatedEmployee, Authentication authentication) {
        Optional<Employee> employeeOpt = employeeRepository.findById(id);

        if (employeeOpt.isPresent()) {
            Employee employee = employeeOpt.get();
            employee.setName(updatedEmployee.get("name"));
            employee.setPosition(updatedEmployee.get("position"));
            employee.setDepartment(updatedEmployee.get("department"));
            employee.setSalary(updatedEmployee.get("salary"));
            employee.setSsn(updatedEmployee.get("ssn"));

            Employee savedEmployee = employeeRepository.save(employee);

            Map<String, Object> employeeMap = Map.of(
                "id", savedEmployee.getId().toString(),
                "name", savedEmployee.getName(),
                "position", savedEmployee.getPosition(),
                "department", savedEmployee.getDepartment(),
                "salary", savedEmployee.getSalary()
            );

            return ResponseEntity.ok(Map.ofEntries(
                Map.entry("user", authentication.getName()),
                Map.entry("role", authentication.getAuthorities().toString()),
                Map.entry("message", "Employee updated successfully"),
                Map.entry("employee", employeeMap)
            ));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id, Authentication authentication) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return ResponseEntity.ok(Map.ofEntries(
                Map.entry("user", authentication.getName()),
                Map.entry("role", authentication.getAuthorities().toString()),
                Map.entry("message", "Employee with ID " + id + " deleted successfully")
            ));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ADMIN only - Get all employees with sensitive data
    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllEmployeesAdmin(Authentication authentication) {
        List<Employee> employees = employeeRepository.findAll();

        List<Map<String, String>> employeeMaps = employees.stream()
            .map(emp -> Map.of(
                "id", emp.getId().toString(),
                "name", emp.getName(),
                "position", emp.getPosition(),
                "department", emp.getDepartment(),
                "salary", emp.getSalary(),
                "ssn", emp.getSsn()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(Map.ofEntries(
            Map.entry("user", authentication.getName()),
            Map.entry("role", authentication.getAuthorities().toString()),
            Map.entry("message", "Admin access - showing all employee data including sensitive information"),
            Map.entry("employees", employeeMaps)
        ));
    }
}
