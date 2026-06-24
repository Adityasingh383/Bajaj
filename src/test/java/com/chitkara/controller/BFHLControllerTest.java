package com.chitkara.controller;

import com.chitkara.dto.RequestDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration Tests for BFHL Controller
 */
@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("BFHL Controller Integration Tests")
public class BFHLControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        // Setup can be extended if needed
    }

    @Test
    @DisplayName("POST /bfhl with valid request - Example A")
    void testPostBfhlExampleA() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("a", "1", "334", "4", "R", "$"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        MvcResult result = mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.user_id").value("john_doe_17091999"))
                .andExpect(jsonPath("$.email").value("john@xyz.com"))
                .andExpect(jsonPath("$.roll_number").value("ABCD123"))
                .andExpect(jsonPath("$.odd_numbers", hasItems("1")))
                .andExpect(jsonPath("$.even_numbers", hasItems("334", "4")))
                .andExpect(jsonPath("$.alphabets", hasItems("A", "R")))
                .andExpect(jsonPath("$.special_characters", hasItems("$")))
                .andExpect(jsonPath("$.sum").value("339"))
                .andExpect(jsonPath("$.concat_string").value("Ra"))
                .andReturn();

        assertThat(result.getResponse().getStatus()).isEqualTo(200);
    }

    @Test
    @DisplayName("POST /bfhl with valid request - Example B")
    void testPostBfhlExampleB() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.odd_numbers", hasItems("5")))
                .andExpect(jsonPath("$.even_numbers", hasItems("2", "4", "92")))
                .andExpect(jsonPath("$.alphabets", hasItems("A", "Y", "B")))
                .andExpect(jsonPath("$.special_characters", hasItems("&", "-", "*")))
                .andExpect(jsonPath("$.sum").value("103"))
                .andExpect(jsonPath("$.concat_string").value("ByA"));
    }

    @Test
    @DisplayName("POST /bfhl with valid request - Example C")
    void testPostBfhlExampleC() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("A", "ABCD", "DOE"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.odd_numbers", hasSize(0)))
                .andExpect(jsonPath("$.even_numbers", hasSize(0)))
                .andExpect(jsonPath("$.alphabets", hasItems("A", "ABCD", "DOE")))
                .andExpect(jsonPath("$.special_characters", hasSize(0)))
                .andExpect(jsonPath("$.sum").value("0"))
                .andExpect(jsonPath("$.concat_string").value("EoDdCbAa"));
    }

    @Test
    @DisplayName("POST /bfhl with empty array")
    void testPostBfhlEmptyArray() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList());
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(false));
    }

    @Test
    @DisplayName("POST /bfhl with only numbers")
    void testPostBfhlOnlyNumbers() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("1", "2", "3", "4", "5"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.odd_numbers", hasItems("1", "3", "5")))
                .andExpect(jsonPath("$.even_numbers", hasItems("2", "4")))
                .andExpect(jsonPath("$.alphabets", hasSize(0)))
                .andExpect(jsonPath("$.special_characters", hasSize(0)))
                .andExpect(jsonPath("$.sum").value("15"));
    }

    @Test
    @DisplayName("POST /bfhl with only alphabets")
    void testPostBfhlOnlyAlphabets() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("a", "b", "c"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.odd_numbers", hasSize(0)))
                .andExpect(jsonPath("$.even_numbers", hasSize(0)))
                .andExpect(jsonPath("$.alphabets", hasItems("A", "B", "C")))
                .andExpect(jsonPath("$.special_characters", hasSize(0)))
                .andExpect(jsonPath("$.sum").value("0"))
                .andExpect(jsonPath("$.concat_string").value("CbA"));
    }

    @Test
    @DisplayName("POST /bfhl with only special characters")
    void testPostBfhlOnlySpecialCharacters() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("!", "@", "#"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.odd_numbers", hasSize(0)))
                .andExpect(jsonPath("$.even_numbers", hasSize(0)))
                .andExpect(jsonPath("$.alphabets", hasSize(0)))
                .andExpect(jsonPath("$.special_characters", hasItems("!", "@", "#")))
                .andExpect(jsonPath("$.sum").value("0"));
    }

    @Test
    @DisplayName("GET /bfhl/health endpoint")
    void testHealthEndpoint() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/bfhl/health"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("BFHL API is running")));
    }

    @Test
    @DisplayName("POST /bfhl - verify response structure")
    void testResponseStructure() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("a", "1"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act & Assert
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").exists())
                .andExpect(jsonPath("$.user_id").exists())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.roll_number").exists())
                .andExpect(jsonPath("$.odd_numbers").exists())
                .andExpect(jsonPath("$.even_numbers").exists())
                .andExpect(jsonPath("$.alphabets").exists())
                .andExpect(jsonPath("$.special_characters").exists())
                .andExpect(jsonPath("$.sum").exists())
                .andExpect(jsonPath("$.concat_string").exists());
    }

    @Test
    @DisplayName("POST /bfhl - numbers returned as strings")
    void testNumbersAsStrings() throws Exception {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("1", "2", "3"));
        String jsonRequest = objectMapper.writeValueAsString(request);

        // Act
        MvcResult result = mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isOk())
                .andReturn();

        // Assert - Check that numbers are returned as strings
        String responseBody = result.getResponse().getContentAsString();
        assertThat(responseBody).contains("\"odd_numbers\":[\"1\",\"3\"]");
        assertThat(responseBody).contains("\"even_numbers\":[\"2\"]");
        assertThat(responseBody).contains("\"sum\":\"6\"");
    }
}
