package com.azizov.test_task;

import com.azizov.test_task.controller.StudentController;
import com.azizov.test_task.dto.StudentRequestDto;
import com.azizov.test_task.dto.StudentResponseDto;
import com.azizov.test_task.service.StudentService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createStudent_ValidRequest_ReturnCreated() throws Exception {

        StudentRequestDto requestDto = new StudentRequestDto("021123536893", "Мадияр", "Ахметов", "87752341452");
        StudentResponseDto responseDto = new StudentResponseDto(1L, "021123536893", "Мадияр", "Ахметов", "87752341452", LocalDateTime.now(), LocalDateTime.now());

        when(studentService.createStudent(any(StudentRequestDto.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1L))
            .andExpect(jsonPath("$.iin").value("021123536893"))
            .andExpect(jsonPath("$.firstName").value("Мадияр"));

    }

    @Test
    void createStudent_InvalidRequest_ReturnBadRequest() throws Exception {
        StudentRequestDto invalidRequestDto = new StudentRequestDto("12345678901", "", "Ахметов", "+77776665544");

        // When & Then
        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequestDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.validationErrors.iin").value("ИИН должен состоять ровно из 12 цифр"))
                .andExpect(jsonPath("$.validationErrors.firstName").value("Имя обязательно для заполнения"));
    }
}
