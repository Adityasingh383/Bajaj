package com.chitkara.service;

import com.chitkara.dto.RequestDTO;
import com.chitkara.dto.ResponseDTO;

/**
 * Service interface for BFHL API business logic
 */
public interface BFHLService {
    /**
     * Process the input array and categorize the data
     *
     * @param request the request containing array of data
     * @return ResponseDTO with categorized data
     */
    ResponseDTO processData(RequestDTO request);
}
