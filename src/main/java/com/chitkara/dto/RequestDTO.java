package com.chitkara.dto;

import java.util.List;
import java.util.Objects;

/**
 * Request DTO for BFHL API
 * Accepts an array of data elements
 */
public class RequestDTO {
    private List<String> data;

    public RequestDTO() {
    }

    public RequestDTO(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RequestDTO that = (RequestDTO) o;
        return Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data);
    }

    @Override
    public String toString() {
        return "RequestDTO{" +
                "data=" + data +
                '}';
    }
}
