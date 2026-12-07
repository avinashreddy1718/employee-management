
package org.example.controller;

import org.example.Employee;
import org.example.jwt.JwtService;
import org.example.repository.EmployeeRepository;
import org.example.service.EmployeeAsyncService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(EmployeeController.class)
@AutoConfigureMockMvc(addFilters = false)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeRepository employeeRepository;

    @MockitoBean
    private EmployeeAsyncService employeeAsyncService;

    @MockitoBean
    private JwtService jwtService;

    // TEST 1: Get all employees
    @Test
    void testGetAllEmployees() throws Exception {

        Employee employee = new Employee();
        employee.setName("John");
        employee.setRole("Java Developer");
        employee.setSalary(50000.0);
        employee.setDepartmentId(1);

        when(employeeRepository.findAll())
                .thenReturn(List.of(employee));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("John"));
    }

    // TEST 2: Get employee by ID
    @Test
    void testGetEmployeeById() throws Exception {

        Employee employee = new Employee();
        employee.setName("John");
        employee.setRole("Java Developer");
        employee.setSalary(50000.0);
        employee.setDepartmentId(1);

        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(employee));

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));
    }

    // TEST 3: Add employee
    @Test
    void testAddEmployee() throws Exception {

        Employee employee = new Employee();
        employee.setName("David");
        employee.setRole("Backend Developer");
        employee.setSalary(60000.0);
        employee.setDepartmentId(2);

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "David",
                                    "role": "Backend Developer",
                                    "salary": 60000.0,
                                    "departmentId": 2
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("David"));
    }

    // TEST 4: Reject employee with blank name
    @Test
    void testAddEmployeeWithBlankName() throws Exception {

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "",
                                    "role": "Java Developer",
                                    "salary": 50000.0,
                                    "departmentId": 1
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    // TEST 5: Delete employee
    @Test
    void testDeleteEmployee() throws Exception {

        Employee employee = new Employee();
        employee.setName("John");
        employee.setRole("Java Developer");
        employee.setSalary(50000.0);
        employee.setDepartmentId(1);

        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(employee));

        mockMvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNoContent());

        verify(employeeRepository).delete(employee);
    }
}
