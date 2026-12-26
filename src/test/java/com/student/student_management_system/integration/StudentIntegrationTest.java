package com.student.student_management_system.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createStudent_shouldSaveStudent() throws Exception {

        mockMvc.perform(post("/students")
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

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Arun"))
                .andExpect(jsonPath("$[0].email").value("arun@gmail.com"))
                .andExpect(jsonPath("$[0].age").value(20));
    }

    @Test
    void getStudentById_shouldReturnStudentFromDatabase() throws Exception {

        // Step 1: Create a student
        String response = mockMvc.perform(post("/students")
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

        // Step 2: Extract the generated ID
        ObjectMapper objectMapper = new ObjectMapper();

        long studentId = objectMapper.readTree(response)
                .get("id")
                .asLong();

        // Step 3: Retrieve student using the generated ID
        mockMvc.perform(get("/students/" + studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bala"))
                .andExpect(jsonPath("$.email").value("bala@gmail.com"))
                .andExpect(jsonPath("$.age").value(21));
    }@Test
    void updateStudent_shouldUpdateStudentInDatabase() throws Exception {

        // Step 1: Create a student
        String response = mockMvc.perform(post("/students")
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

        // Step 2: Extract generated ID
        ObjectMapper objectMapper = new ObjectMapper();

        long studentId = objectMapper.readTree(response)
                .get("id")
                .asLong();

        // Step 3: Update the student
        mockMvc.perform(put("/students/" + studentId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "name": "Arun Updated",
                                "email": "arunupdated@gmail.com",
                                "age": 22
                            }
                            """))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Arun Updated"))
                .andExpect(jsonPath("$.email").value("arunupdated@gmail.com"))
                .andExpect(jsonPath("$.age").value(22));

        // Step 4: Verify updated data from database
        mockMvc.perform(get("/students/" + studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Arun Updated"));
    }
    @Test
    void deleteStudent_shouldDeleteStudentFromDatabase() throws Exception {

        // Step 1: Create a student
        String response = mockMvc.perform(post("/students")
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

        // Step 2: Extract generated ID
        ObjectMapper objectMapper = new ObjectMapper();

        long studentId = objectMapper.readTree(response)
                .get("id")
                .asLong();

        // Step 3: Delete the student
        mockMvc.perform(delete("/students/delete/" + studentId))
                .andExpect(status().isNoContent());

        // Step 4: Verify student no longer exists
        mockMvc.perform(get("/students/" + studentId))
                .andExpect(status().isNotFound());
    }
}