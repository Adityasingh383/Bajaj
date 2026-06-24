package com.chitkara.service;

import com.chitkara.dto.RequestDTO;
import com.chitkara.dto.ResponseDTO;
import com.chitkara.service.impl.BFHLServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

/**
 * Unit Tests for BFHL Service
 */
@DisplayName("BFHL Service Tests")
public class BFHLServiceTest {

    private BFHLService bfhlService;

    @BeforeEach
    void setUp() {
        bfhlService = new BFHLServiceImpl();
        // Set test values for user properties
        ReflectionTestUtils.setField(bfhlService, "userFullName", "john_doe");
        ReflectionTestUtils.setField(bfhlService, "dateOfBirth", "17091999");
        ReflectionTestUtils.setField(bfhlService, "email", "john@xyz.com");
        ReflectionTestUtils.setField(bfhlService, "rollNumber", "ABCD123");
    }

    @Test
    @DisplayName("Example A: Test with mixed data - numbers, letters, and special characters")
    void testExampleA() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("a", "1", "334", "4", "R", "$"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isTrue();
        assertThat(response.getUserId()).isEqualTo("john_doe_17091999");
        assertThat(response.getEmail()).isEqualTo("john@xyz.com");
        assertThat(response.getRollNumber()).isEqualTo("ABCD123");

        assertThat(response.getOddNumbers()).containsExactlyInAnyOrder("1");
        assertThat(response.getEvenNumbers()).containsExactlyInAnyOrder("334", "4");
        assertThat(response.getAlphabets()).containsExactlyInAnyOrder("A", "R");
        assertThat(response.getSpecialCharacters()).containsExactlyInAnyOrder("$");

        assertThat(response.getSum()).isEqualTo("339");
        assertThat(response.getConcatString()).isEqualTo("Ra");
    }

    @Test
    @DisplayName("Example B: Test with multiple special characters")
    void testExampleB() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isTrue();
        assertThat(response.getOddNumbers()).containsExactlyInAnyOrder("5");
        assertThat(response.getEvenNumbers()).containsExactlyInAnyOrder("2", "4", "92");
        assertThat(response.getAlphabets()).containsExactlyInAnyOrder("A", "Y", "B");
        assertThat(response.getSpecialCharacters()).containsExactlyInAnyOrder("&", "-", "*");
        assertThat(response.getSum()).isEqualTo("103");
        assertThat(response.getConcatString()).isEqualTo("ByA");
    }

    @Test
    @DisplayName("Example C: Test with only strings")
    void testExampleC() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("A", "ABCD", "DOE"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isTrue();
        assertThat(response.getOddNumbers()).isEmpty();
        assertThat(response.getEvenNumbers()).isEmpty();
        assertThat(response.getAlphabets()).containsExactlyInAnyOrder("A", "ABCD", "DOE");
        assertThat(response.getSpecialCharacters()).isEmpty();
        assertThat(response.getSum()).isEqualTo("0");
        assertThat(response.getConcatString()).isEqualTo("EoDdCbAa");
    }

    @Test
    @DisplayName("Test with empty data array")
    void testEmptyArray() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList());

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isFalse();
        assertThat(response.getSum()).isEqualTo("0");
    }

    @Test
    @DisplayName("Test with null request")
    void testNullRequest() {
        // Arrange
        RequestDTO request = null;

        // Act & Assert - Service should handle null gracefully
        ResponseDTO response = bfhlService.processData(request);
        assertThat(response.getIsSuccess()).isFalse();
        assertThat(response.getSum()).isEqualTo("0");
    }

    @Test
    @DisplayName("Test with only numbers")
    void testOnlyNumbers() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("1", "2", "3", "4", "5", "6"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isTrue();
        assertThat(response.getOddNumbers()).containsExactlyInAnyOrder("1", "3", "5");
        assertThat(response.getEvenNumbers()).containsExactlyInAnyOrder("2", "4", "6");
        assertThat(response.getAlphabets()).isEmpty();
        assertThat(response.getSpecialCharacters()).isEmpty();
        assertThat(response.getSum()).isEqualTo("21");
        assertThat(response.getConcatString()).isEmpty();
    }

    @Test
    @DisplayName("Test with only alphabets")
    void testOnlyAlphabets() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("a", "b", "c", "X", "Y", "Z"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isTrue();
        assertThat(response.getOddNumbers()).isEmpty();
        assertThat(response.getEvenNumbers()).isEmpty();
        assertThat(response.getAlphabets()).containsExactlyInAnyOrder("A", "B", "C", "X", "Y", "Z");
        assertThat(response.getSpecialCharacters()).isEmpty();
        assertThat(response.getSum()).isEqualTo("0");
    }

    @Test
    @DisplayName("Test with only special characters")
    void testOnlySpecialCharacters() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("!", "@", "#", "$", "%", "^"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isTrue();
        assertThat(response.getOddNumbers()).isEmpty();
        assertThat(response.getEvenNumbers()).isEmpty();
        assertThat(response.getAlphabets()).isEmpty();
        assertThat(response.getSpecialCharacters()).containsExactlyInAnyOrder("!", "@", "#", "$", "%", "^");
        assertThat(response.getSum()).isEqualTo("0");
    }

    @Test
    @DisplayName("Test alternating caps concatenation logic")
    void testAlternatingCapsLogic() {
        // Arrange - test with "abc" which should give "CbA"
        RequestDTO request = new RequestDTO(Arrays.asList("a", "b", "c"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getConcatString()).isEqualTo("CbA");
    }

    @Test
    @DisplayName("Test with large numbers")
    void testLargeNumbers() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("1000", "2000", "3000"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getIsSuccess()).isTrue();
        assertThat(response.getEvenNumbers()).containsExactlyInAnyOrder("1000", "2000", "3000");
        assertThat(response.getSum()).isEqualTo("6000");
    }

    @Test
    @DisplayName("Test sum calculation with mixed numbers")
    void testSumCalculation() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("10", "20", "30", "5"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getSum()).isEqualTo("65");
    }

    @Test
    @DisplayName("Test case sensitivity - all alphabets should be uppercase")
    void testCaseSensitivity() {
        // Arrange
        RequestDTO request = new RequestDTO(Arrays.asList("a", "B", "c", "D"));

        // Act
        ResponseDTO response = bfhlService.processData(request);

        // Assert
        assertThat(response.getAlphabets())
                .allMatch(s -> s.equals(s.toUpperCase()),
                        "All alphabets should be uppercase");
    }
}
