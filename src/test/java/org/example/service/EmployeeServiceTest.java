
package org.example.service;

import org.example.Employee;
import org.example.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeAsyncService employeeAsyncService;

    @Test
    void testGenerateSalaryReport() {

        Employee emp1 = new Employee();
        emp1.setName("John");
        emp1.setSalary(50000.0);

        Employee emp2 = new Employee();
        emp2.setName("David");
        emp2.setSalary(60000.0);

        when(employeeRepository.findAll())
                .thenReturn(List.of(emp1, emp2));

        CompletableFuture<String> result =
                employeeAsyncService.generateSalaryReport();

        assertEquals(
                "Total Employees: 2, Total Salary: 110000.0",
                result.join()
        );

        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    void testGenerateSalaryReportWithNoEmployees() {

        when(employeeRepository.findAll())
                .thenReturn(List.of());

        CompletableFuture<String> result =
                employeeAsyncService.generateSalaryReport();

        assertEquals(
                "Total Employees: 0, Total Salary: 0.0",
                result.join()
        );

        verify(employeeRepository).findAll();
    }

    @Test
    void testGenerateSalaryReportWhenRepositoryFails() {

        when(employeeRepository.findAll())
                .thenThrow(new RuntimeException("Database error"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> employeeAsyncService.generateSalaryReport()
        );

        assertEquals("Database error", exception.getMessage());
    }

    @Test
    void testFindEmployeeByAnyId() {

        Employee employee = new Employee();
        employee.setName("John");
        employee.setSalary(50000.0);

        when(employeeRepository.findById(anyInt()))
                .thenReturn(java.util.Optional.of(employee));

        Employee result = employeeRepository.findById(10).orElse(null);

        assertEquals("John", result.getName());

        verify(employeeRepository).findById(10);
    }
}
