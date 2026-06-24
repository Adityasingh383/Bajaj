package com.chitkara.service.impl;

import com.chitkara.dto.RequestDTO;
import com.chitkara.dto.ResponseDTO;
import com.chitkara.service.BFHLService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Implementation of BFHL Service
 * Handles data processing and categorization
 */
@Service
public class BFHLServiceImpl implements BFHLService {

    @Value("${bfhl.user.full-name:john_doe}")
    private String userFullName;

    @Value("${bfhl.user.dob:17091999}")
    private String dateOfBirth;

    @Value("${bfhl.user.email:john@xyz.com}")
    private String email;

    @Value("${bfhl.user.roll-number:ABCD123}")
    private String rollNumber;

    @Override
    public ResponseDTO processData(RequestDTO request) {
        try {
            if (request == null || request.getData() == null || request.getData().isEmpty()) {
                return buildFailureResponse();
            }

            List<String> oddNumbers = new ArrayList<>();
            List<String> evenNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialCharacters = new ArrayList<>();
            long sum = 0;
            List<Character> alphabetCharacters = new ArrayList<>();

            // Process each element in the input array
            for (String element : request.getData()) {
                if (element == null || element.isEmpty()) {
                    continue;
                }

                // Check if entire element is a number
                if (isNumeric(element)) {
                    long number = Long.parseLong(element);
                    if (number % 2 == 0) {
                        evenNumbers.add(element);
                    } else {
                        oddNumbers.add(element);
                    }
                    sum += number;
                }
                // Check if entire element is alphabetic
                else if (isAlphabetic(element)) {
                    alphabets.add(element.toUpperCase());
                    // Extract individual characters for concatenation
                    for (char c : element.toCharArray()) {
                        alphabetCharacters.add(Character.toUpperCase(c));
                    }
                }
                // Check if it contains multiple characters (mixed or special)
                else if (element.length() > 1) {
                    // Multi-character string that contains mixed types - treat as alphabet if it has letters
                    if (element.chars().anyMatch(Character::isLetter)) {
                        alphabets.add(element.toUpperCase());
                        for (char c : element.toCharArray()) {
                            if (Character.isLetter(c)) {
                                alphabetCharacters.add(Character.toUpperCase(c));
                            }
                        }
                    }
                }
                // Single character checks
                else {
                    char ch = element.charAt(0);
                    if (Character.isDigit(ch)) {
                        long number = Long.parseLong(element);
                        if (number % 2 == 0) {
                            evenNumbers.add(element);
                        } else {
                            oddNumbers.add(element);
                        }
                        sum += number;
                    } else if (Character.isLetter(ch)) {
                        alphabets.add(element.toUpperCase());
                        alphabetCharacters.add(Character.toUpperCase(ch));
                    } else {
                        specialCharacters.add(element);
                    }
                }
            }

            // Generate concatenation string with alternating caps in reverse order
            String concatString = generateAlternatingCapsString(alphabetCharacters);

            ResponseDTO response = new ResponseDTO();
            response.setIsSuccess(true);
            response.setUserId(userFullName + "_" + dateOfBirth);
            response.setEmail(email);
            response.setRollNumber(rollNumber);
            response.setOddNumbers(oddNumbers);
            response.setEvenNumbers(evenNumbers);
            response.setAlphabets(alphabets);
            response.setSpecialCharacters(specialCharacters);
            response.setSum(String.valueOf(sum));
            response.setConcatString(concatString);
            return response;

        } catch (Exception e) {
            return buildFailureResponse();
        }
    }

    /**
     * Check if a string is numeric
     */
    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if a string contains only alphabetic characters
     */
    private boolean isAlphabetic(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.matches("^[a-zA-Z]+$");
    }

    /**
     * Generate concatenation string with alternating capitalization in reverse order
     * Example: [A, B, C] -> "CbA"
     */
    private String generateAlternatingCapsString(List<Character> characters) {
        if (characters == null || characters.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        // Reverse the list
        Collections.reverse(characters);

        // Apply alternating caps
        for (int i = 0; i < characters.size(); i++) {
            char c = characters.get(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }

        return result.toString();
    }

    /**
     * Build failure response
     */
    private ResponseDTO buildFailureResponse() {
        return ResponseDTO.builder()
                .isSuccess(false)
                .userId(userFullName + "_" + dateOfBirth)
                .email(email)
                .rollNumber(rollNumber)
                .oddNumbers(new ArrayList<>())
                .evenNumbers(new ArrayList<>())
                .alphabets(new ArrayList<>())
                .specialCharacters(new ArrayList<>())
                .sum("0")
                .concatString("")
                .build();
    }
}
