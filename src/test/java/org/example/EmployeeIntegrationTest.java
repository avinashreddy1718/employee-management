
package org.example;

import org.example.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EmployeeIntegrationTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testSaveAndFindEmployee() {

        Employee employee = new Employee();
        employee.setName("Integration Test");
        employee.setRole("Java Developer");
        employee.setSalary(85000.0);
        employee.setDepartmentId(1);

        Employee savedEmployee = employeeRepository.save(employee);

        assertNotNull(savedEmployee.getId());

        Employee foundEmployee = employeeRepository
                .findById(savedEmployee.getId())
                .orElse(null);

        assertNotNull(foundEmployee);
        assertEquals("Integration Test", foundEmployee.getName());
        assertEquals("Java Developer", foundEmployee.getRole());
    }

    @Test
    void testFindByRole() {

        Employee employee = new Employee();
        employee.setName("Role Test");
        employee.setRole("Integration Search Developer");
        employee.setSalary(90000.0);
        employee.setDepartmentId(2);

        employeeRepository.save(employee);

        var employees = employeeRepository
                .findByRole("Integration Search Developer");

        assertFalse(employees.isEmpty());
        assertEquals(
                "Role Test",
                employees.get(0).getName()
        );
    }

    @Test
    void testFindByDepartmentId() {

        Employee employee = new Employee();
        employee.setName("Department Test");
        employee.setRole("Java Developer");
        employee.setSalary(95000.0);
        employee.setDepartmentId(9876);

        employeeRepository.save(employee);

        var employees = employeeRepository
                .findByDepartmentId(9876);

        assertFalse(employees.isEmpty());
        assertEquals(
                "Department Test",
                employees.get(0).getName()
        );
    }
}
