package org.example.service;

import org.example.Employee;
import org.example.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class EmployeeAsyncService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeAsyncService.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeAsyncService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Async("taskExecutor")
    public CompletableFuture<String> generateSalaryReport() {

        logger.info("Report started on thread: {}",
                Thread.currentThread().getName());

        List<Employee> employees = employeeRepository.findAll();

        double totalSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        String report = "Total Employees: " + employees.size()
                + ", Total Salary: " + totalSalary;

        logger.info("Report completed.");

        return CompletableFuture.completedFuture(report);
    }
}