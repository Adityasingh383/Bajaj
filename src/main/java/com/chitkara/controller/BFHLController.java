package com.chitkara.controller;

import com.chitkara.dto.RequestDTO;
import com.chitkara.dto.ResponseDTO;
import com.chitkara.service.BFHLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for BFHL API
 * Handles POST requests to /bfhl endpoint
 */
@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*", maxAge = 3600)
public class BFHLController {

    @Autowired
    private BFHLService bfhlService;

    /**
     * POST endpoint for processing array data
     *
     * @param request RequestDTO containing array of data
     * @return ResponseEntity with ResponseDTO
     */
    @PostMapping
    public ResponseEntity<ResponseDTO> processArray(@RequestBody RequestDTO request) {
        try {
            ResponseDTO response = bfhlService.processData(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET endpoint for health check (optional)
     *
     * @return simple health check message
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("BFHL API is running");
    }
}
