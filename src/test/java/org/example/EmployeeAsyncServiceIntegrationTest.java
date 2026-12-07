
package org.example;

import org.example.repository.EmployeeRepository;
import org.example.service.EmployeeAsyncService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class EmployeeAsyncServiceIntegrationTest {

    @Autowired
    private EmployeeAsyncService employeeAsyncService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testGenerateSalaryReport() throws Exception {

        // Clear the test database
        employeeRepository.deleteAll();

        // Create a test employee
        Employee employee = new Employee();
        employee.setName("Async Test");
        employee.setRole("Java Developer");
        employee.setSalary(85000.0);
        employee.setDepartmentId(1);

        employeeRepository.save(employee);

        // Call the asynchronous service
        String report = employeeAsyncService
                .generateSalaryReport()
                .get(5, TimeUnit.SECONDS);

        // Verify the report
        assertEquals(
                "Total Employees: 1, Total Salary: 85000.0",
                report
        );

        // Clean up
        employeeRepository.deleteAll();
    }
}
