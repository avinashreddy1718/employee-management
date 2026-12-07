
package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class JwtAuthenticationIntegrationTest {

    private static final String ADMIN_TEST_PASSWORD = "test-admin-password";
    private static final String USER_TEST_PASSWORD = "test-user-password";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testAccessWithoutToken() throws Exception {
        mockMvc.perform(get("/api/employees"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void testLoginAndAccessWithValidToken() throws Exception {

        String loginJson = objectMapper.writeValueAsString(
                Map.of(
                        "username", "admin",
                        "password", ADMIN_TEST_PASSWORD
                )
        );

        String loginResponse = mockMvc.perform(
                        post("/api/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(loginJson))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode response = objectMapper.readTree(loginResponse);
        String token = response.get("token").asText();

        mockMvc.perform(get("/api/employees")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void testInvalidJwtToken() throws Exception {
        mockMvc.perform(get("/api/employees")
                        .header("Authorization", "Bearer invalid.token.value"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void testAdminCanDeleteEmployee() throws Exception {

        Employee employee = new Employee();
        employee.setName("Admin Test");
        employee.setRole("Java Developer");
        employee.setSalary(85000.0);
        employee.setDepartmentId(1);

        Employee savedEmployee = employeeRepository.save(employee);

        String loginJson = objectMapper.writeValueAsString(
                Map.of(
                        "username", "admin",
                        "password", ADMIN_TEST_PASSWORD
                )
        );

        String loginResponse = mockMvc.perform(
                        post("/api/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(loginJson))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String jwt = objectMapper
                .readTree(loginResponse)
                .get("token")
                .asText();

        mockMvc.perform(delete("/api/employees/" + savedEmployee.getId())
                        .header("Authorization", "Bearer " + jwt))
                .andExpect(status().isNoContent());
    }

    @Test
    void testUserCannotDeleteEmployee() throws Exception {

        Employee employee = new Employee();
        employee.setName("User Test");
        employee.setRole("Java Developer");
        employee.setSalary(75000.0);
        employee.setDepartmentId(1);

        Employee savedEmployee = employeeRepository.save(employee);

        String loginJson = objectMapper.writeValueAsString(
                Map.of(
                        "username", "user",
                        "password", USER_TEST_PASSWORD
                )
        );

        String loginResponse = mockMvc.perform(
                        post("/api/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(loginJson))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String jwt = objectMapper
                .readTree(loginResponse)
                .get("token")
                .asText();

        mockMvc.perform(delete("/api/employees/" + savedEmployee.getId())
                        .header("Authorization", "Bearer " + jwt))
                .andExpect(status().isForbidden());
    }
}
