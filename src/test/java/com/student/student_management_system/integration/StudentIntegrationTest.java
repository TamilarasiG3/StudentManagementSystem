package com.student.student_management_system.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.student_management_system.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private String generateAdminToken() {
        return jwtService.generateToken("testAdmin", "ADMIN");
    }

    @Test
    void createStudent_shouldSaveStudent() throws Exception {

        String token = generateAdminToken();

        mockMvc.perform(post("/students")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Arun",
                                    "email": "arun@gmail.com",
                                    "age": 20
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Arun"))
                .andExpect(jsonPath("$.email").value("arun@gmail.com"))
                .andExpect(jsonPath("$.age").value(20));

        mockMvc.perform(get("/students")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.name == 'Arun')]").exists());
    }

    @Test
    void getStudentById_shouldReturnStudentFromDatabase() throws Exception {

        String token = generateAdminToken();

        String response = mockMvc.perform(post("/students")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Bala",
                                    "email": "bala@gmail.com",
                                    "age": 21
                                }
                                """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long studentId = objectMapper.readTree(response)
                .get("id")
                .asLong();

        mockMvc.perform(get("/students/" + studentId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bala"))
                .andExpect(jsonPath("$.email").value("bala@gmail.com"))
                .andExpect(jsonPath("$.age").value(21));
    }

    @Test
    void updateStudent_shouldUpdateStudentInDatabase() throws Exception {

        String token = generateAdminToken();

        String response = mockMvc.perform(post("/students")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Arun",
                                    "email": "arun@gmail.com",
                                    "age": 20
                                }
                                """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long studentId = objectMapper.readTree(response)
                .get("id")
                .asLong();

        mockMvc.perform(put("/students/" + studentId)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Arun Updated",
                                    "email": "arunupdated@gmail.com",
                                    "age": 22
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Arun Updated"))
                .andExpect(jsonPath("$.email").value("arunupdated@gmail.com"))
                .andExpect(jsonPath("$.age").value(22));

        mockMvc.perform(get("/students/" + studentId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Arun Updated"));
    }

    @Test
    void deleteStudent_shouldDeleteStudentFromDatabase() throws Exception {

        String token = generateAdminToken();

        String response = mockMvc.perform(post("/students")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Arun",
                                    "email": "arun@gmail.com",
                                    "age": 20
                                }
                                """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long studentId = objectMapper.readTree(response)
                .get("id")
                .asLong();

        mockMvc.perform(delete("/students/delete/" + studentId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/students/" + studentId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }

    @Test
    void studentRole_shouldNotCreateStudent() throws Exception {

        String token = jwtService.generateToken("testStudent", "STUDENT");

        mockMvc.perform(post("/students")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Test",
                                    "email": "test@gmail.com",
                                    "age": 20
                                }
                                """))
                .andExpect(status().isForbidden());
    }

    @Test
    void unauthenticatedUser_shouldNotAccessStudents() throws Exception {

        mockMvc.perform(get("/students"))
                .andExpect(status().isUnauthorized());
    }
}
