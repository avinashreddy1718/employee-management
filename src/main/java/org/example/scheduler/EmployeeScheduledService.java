package org.example.scheduler;

import org.example.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class EmployeeScheduledService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeScheduledService.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeScheduledService(
            EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Scheduled(cron = "0 21 13 * * MON-FRI")
    public void generateEmployeeReport() {

        long totalEmployees = employeeRepository.count();

        logger.info(
                "Scheduled Employee Report: Total Employees = {}",
                totalEmployees
        );
    }
}