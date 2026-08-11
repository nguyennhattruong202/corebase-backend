package com.truong.corebase.controller;

import com.truong.corebase.test.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.is;

@Transactional
@Sql(
        scripts = {
                "/sql/cleanup.sql",
                "/sql/campus-data.sql",
                "/sql/teacher-data.sql",
                "/sql/course-class-data.sql"
        },
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
public class CourseClassControllerIT extends AbstractIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "USER")
    @DisplayName("GET /api/v1/classes: 200 và trả về danh sách")
    void getClasses_shouldReturn200_whenAuthenticated() throws Exception {
        mockMvc.perform(get("/api/v1/classes")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content").isArray())
                .andExpect(jsonPath("$.data.totalElements").isNumber());
    }

    @Test
    @WithMockUser(roles = "USER")
    @DisplayName("GET /api/v1/classes?status=ACTIVE: chỉ trả về lớp active")
    void getClasses_shouldFilterByStatus() throws Exception {
        mockMvc.perform(get("/api/v1/classes").param("status", "ACTIVE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[*].status",
                        everyItem(is("ACTIVE"))));
    }
}
