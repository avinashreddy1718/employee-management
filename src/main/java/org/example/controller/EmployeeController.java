
package org.example.controller;

import org.example.Employee;
import org.example.exception.EmployeeNotFoundException;
import org.example.repository.EmployeeRepository;
import org.example.service.EmployeeAsyncService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final EmployeeAsyncService employeeAsyncService;

    // Constructor injection
    public EmployeeController(
            EmployeeRepository employeeRepository,
            EmployeeAsyncService employeeAsyncService) {

        this.employeeRepository = employeeRepository;
        this.employeeAsyncService = employeeAsyncService;
    }

    // 1. Get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // 2. Get employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with ID: " + id));
    }

    // 3. Add employee
    @PostMapping
    public ResponseEntity<Employee> addEmployee(
            @Valid @RequestBody Employee employee) {

        Employee savedEmployee = employeeRepository.save(employee);

        return new ResponseEntity<>(
                savedEmployee, HttpStatus.CREATED);
    }

    // 4. Update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Integer id,
            @Valid @RequestBody Employee updatedEmployee) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with ID: " + id));

        employee.setName(updatedEmployee.getName());
        employee.setRole(updatedEmployee.getRole());
        employee.setSalary(updatedEmployee.getSalary());
        employee.setDepartmentId(updatedEmployee.getDepartmentId());

        return employeeRepository.save(employee);
    }

    // 5. Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Integer id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with ID: " + id));

        employeeRepository.delete(employee);

        return ResponseEntity.noContent().build();
    }

    // 6. Search employees by role
    @GetMapping("/role/{role}")
    public List<Employee> getEmployeesByRole(@PathVariable String role) {
        return employeeRepository.findByRole(role);
    }

    // 7. Search employees by department
    @GetMapping("/department/{departmentId}")
    public List<Employee> getEmployeesByDepartment(
            @PathVariable Integer departmentId) {

        return employeeRepository.findByDepartmentId(departmentId);
    }

    // 8. Sort employees by salary - ascending
    @GetMapping("/sort/salary")
    public List<Employee> sortBySalaryAscending() {
        return employeeRepository.findAll(
                Sort.by("salary").ascending());
    }

    // 9. Sort employees by salary - descending
    @GetMapping("/sort/salary/desc")
    public List<Employee> sortBySalaryDescending() {
        return employeeRepository.findAll(
                Sort.by("salary").descending());
    }

    // 10. Pagination with salary sorting
    @GetMapping("/page")
    public Page<Employee> getEmployeesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return employeeRepository.findAll(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("salary").ascending()
                )
        );
    }

    // 11. Generate salary report asynchronously
    @PostMapping("/report")
    public CompletableFuture<ResponseEntity<String>> generateReport() {

        return employeeAsyncService.generateSalaryReport()
                .thenApply(ResponseEntity::ok);
    }
}
