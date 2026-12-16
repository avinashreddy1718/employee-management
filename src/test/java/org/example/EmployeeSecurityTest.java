
package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.example.jwt.JwtService;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EmployeeSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtService jwtService;

    // TEST 1: USER can view employees
    @Test
    void userCanViewEmployees() throws Exception {

        mockMvc.perform(get("/api/employees")
                        .with(user("user").roles("USER")))
                .andExpect(status().isOk());
    }

    // TEST 2: USER cannot delete employees
    @Test
    void userCannotDeleteEmployees() throws Exception {

        mockMvc.perform(delete("/api/employees/1")
                        .with(user("user").roles("USER")))
                .andExpect(status().isForbidden());
    }

    // TEST 3: ADMIN can access delete endpoint
    @Test
    void adminCanDeleteEmployees() throws Exception {

        mockMvc.perform(delete("/api/employees/1")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isNotFound());
    }

    // TEST 4: USER cannot update employees
    @Test
    void userCannotUpdateEmployees() throws Exception {

        mockMvc.perform(put("/api/employees/1")
                        .with(user("user").roles("USER"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "name": "John Updated",
                                "role": "Java Developer",
                                "salary": 60000.0,
                                "departmentId": 1
                            }
                            """))
                .andExpect(status().isForbidden());
    }

    // TEST 5: ADMIN can update employees
    @Test
    void adminCanUpdateEmployees() throws Exception {

        mockMvc.perform(put("/api/employees/1")
                        .with(user("admin").roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "name": "John Updated",
                                "role": "Java Developer",
                                "salary": 60000.0,
                                "departmentId": 1
                            }
                            """))
                .andExpect(status().isNotFound());
    }
}
