package com.chitkara.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;

/**
 * Response DTO for BFHL API
 * Contains categorized data from the input array
 */
public class ResponseDTO {
    @JsonProperty("is_success")
    private Boolean isSuccess;

    @JsonProperty("user_id")
    private String userId;

    private String email;

    @JsonProperty("roll_number")
    private String rollNumber;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;

    @JsonProperty("even_numbers")
    private List<String> evenNumbers;

    private List<String> alphabets;

    @JsonProperty("special_characters")
    private List<String> specialCharacters;

    private String sum;

    @JsonProperty("concat_string")
    private String concatString;

    public ResponseDTO() {
    }

    public ResponseDTO(Boolean isSuccess,
                       String userId,
                       String email,
                       String rollNumber,
                       List<String> oddNumbers,
                       List<String> evenNumbers,
                       List<String> alphabets,
                       List<String> specialCharacters,
                       String sum,
                       String concatString) {
        this.isSuccess = isSuccess;
        this.userId = userId;
        this.email = email;
        this.rollNumber = rollNumber;
        this.oddNumbers = oddNumbers;
        this.evenNumbers = evenNumbers;
        this.alphabets = alphabets;
        this.specialCharacters = specialCharacters;
        this.sum = sum;
        this.concatString = concatString;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean getIsSuccess() {
        return isSuccess;
    }

    public void setIsSuccess(Boolean isSuccess) {
        this.isSuccess = isSuccess;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public List<String> getOddNumbers() {
        return oddNumbers;
    }

    public void setOddNumbers(List<String> oddNumbers) {
        this.oddNumbers = oddNumbers;
    }

    public List<String> getEvenNumbers() {
        return evenNumbers;
    }

    public void setEvenNumbers(List<String> evenNumbers) {
        this.evenNumbers = evenNumbers;
    }

    public List<String> getAlphabets() {
        return alphabets;
    }

    public void setAlphabets(List<String> alphabets) {
        this.alphabets = alphabets;
    }

    public List<String> getSpecialCharacters() {
        return specialCharacters;
    }

    public void setSpecialCharacters(List<String> specialCharacters) {
        this.specialCharacters = specialCharacters;
    }

    public String getSum() {
        return sum;
    }

    public void setSum(String sum) {
        this.sum = sum;
    }

    public String getConcatString() {
        return concatString;
    }

    public void setConcatString(String concatString) {
        this.concatString = concatString;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResponseDTO that = (ResponseDTO) o;
        return Objects.equals(isSuccess, that.isSuccess) &&
                Objects.equals(userId, that.userId) &&
                Objects.equals(email, that.email) &&
                Objects.equals(rollNumber, that.rollNumber) &&
                Objects.equals(oddNumbers, that.oddNumbers) &&
                Objects.equals(evenNumbers, that.evenNumbers) &&
                Objects.equals(alphabets, that.alphabets) &&
                Objects.equals(specialCharacters, that.specialCharacters) &&
                Objects.equals(sum, that.sum) &&
                Objects.equals(concatString, that.concatString);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isSuccess, userId, email, rollNumber, oddNumbers, evenNumbers, alphabets, specialCharacters, sum, concatString);
    }

    @Override
    public String toString() {
        return "ResponseDTO{" +
                "isSuccess=" + isSuccess +
                ", userId='" + userId + '\'' +
                ", email='" + email + '\'' +
                ", rollNumber='" + rollNumber + '\'' +
                ", oddNumbers=" + oddNumbers +
                ", evenNumbers=" + evenNumbers +
                ", alphabets=" + alphabets +
                ", specialCharacters=" + specialCharacters +
                ", sum='" + sum + '\'' +
                ", concatString='" + concatString + '\'' +
                '}';
    }

    public static class Builder {
        private Boolean isSuccess;
        private String userId;
        private String email;
        private String rollNumber;
        private List<String> oddNumbers;
        private List<String> evenNumbers;
        private List<String> alphabets;
        private List<String> specialCharacters;
        private String sum;
        private String concatString;

        public Builder isSuccess(Boolean isSuccess) {
            this.isSuccess = isSuccess;
            return this;
        }

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder rollNumber(String rollNumber) {
            this.rollNumber = rollNumber;
            return this;
        }

        public Builder oddNumbers(List<String> oddNumbers) {
            this.oddNumbers = oddNumbers;
            return this;
        }

        public Builder evenNumbers(List<String> evenNumbers) {
            this.evenNumbers = evenNumbers;
            return this;
        }

        public Builder alphabets(List<String> alphabets) {
            this.alphabets = alphabets;
            return this;
        }

        public Builder specialCharacters(List<String> specialCharacters) {
            this.specialCharacters = specialCharacters;
            return this;
        }

        public Builder sum(String sum) {
            this.sum = sum;
            return this;
        }

        public Builder concatString(String concatString) {
            this.concatString = concatString;
            return this;
        }

        public ResponseDTO build() {
            return new ResponseDTO(isSuccess, userId, email, rollNumber, oddNumbers, evenNumbers, alphabets, specialCharacters, sum, concatString);
        }
    }
}
