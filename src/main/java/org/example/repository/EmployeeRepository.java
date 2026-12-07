package org.example.repository;

import org.example.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Find employees by role
    List<Employee> findByRole(String role);
    List<Employee> findByDepartmentId(Integer departmentId);

}