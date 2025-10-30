package jp.co.axa.apidemo.controllers;

import jp.co.axa.apidemo.entities.Employee;
import jp.co.axa.apidemo.repositories.EmployeeRepository;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class EmployeeControllerSecurityTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;

    private Long existingId;

    @Before
    public void setup() {
        Employee e = new Employee();
        e.setName("Alice");
        e.setSalary(5000);
        e.setDepartment("IT");
        existingId = employeeRepository.save(e).getId();
    }

    @Test
    public void unauthenticatedRequestsAreRejected() throws Exception {
        mockMvc.perform(get("/api/v1/employees"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void userCanReadButCannotDelete() throws Exception {
        // GET list with user
        mockMvc.perform(get("/api/v1/employees").with(httpBasic("user", "password")))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));

        // Try DELETE as user -> 403
        mockMvc.perform(delete("/api/v1/employees/" + existingId).with(httpBasic("user", "password")))
                .andExpect(status().isForbidden());
    }

    @Test
    public void adminCanDelete() throws Exception {
        mockMvc.perform(delete("/api/v1/employees/" + existingId).with(httpBasic("admin", "admin")))
                .andExpect(status().isNoContent());
    }
}
