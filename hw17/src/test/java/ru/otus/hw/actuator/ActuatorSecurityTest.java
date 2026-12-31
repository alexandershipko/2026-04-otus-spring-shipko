package ru.otus.hw.actuator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ActuatorSecurityTest {

    @Autowired
    private MockMvc mvc;

    @WithMockUser(roles = "ADMIN")
    @ParameterizedTest
    @ValueSource(strings = {"/actuator", "/actuator/health", "/actuator/metrics"})
    void shouldAllowAdmin(String path) throws Exception {
        mvc.perform(get(path)).andExpect(status().isOk());
    }

    @WithMockUser(roles = "ADMIN")
    @Test
    void shouldReportLibraryHealth() throws Exception {
        mvc.perform(get("/actuator/health/library"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.details.bookCount").isNumber());
    }

    @Test
    void shouldExposeOnlyHealthStatusToAnonymous() throws Exception {
        mvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.components").doesNotExist());
    }

    @WithMockUser
    @ParameterizedTest
    @ValueSource(strings = {"/actuator", "/actuator/health/library", "/actuator/metrics"})
    void shouldDenyRegularUser(String path) throws Exception {
        mvc.perform(get(path)).andExpect(status().isForbidden());
    }
}
