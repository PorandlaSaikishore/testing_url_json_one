package com.example.demo.controller;

import com.example.demo.model.SampleResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample")
public class SampleApiController {

    @Value("${api.key}")
    private String apiKey;

    @Value("${api.secret}")
    private String apiSecret;

    @GetMapping
    public ResponseEntity<SampleResponse> getSample(
            @RequestHeader("X-API-Key") String requestApiKey,
            @RequestHeader("X-API-Secret") String requestApiSecret) {

        if (!apiKey.equals(requestApiKey) || !apiSecret.equals(requestApiSecret)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new SampleResponse("Invalid API key or secret", "error"));
        }

        return ResponseEntity.ok(new SampleResponse("Hello from sample API", "success"));
    }
}
