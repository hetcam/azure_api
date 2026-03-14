package com.azure.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/azure")
public class AzureController {

    @GetMapping("/hello")
    public ResponseEntity<String> helloAzure() {
        return ResponseEntity.ok("Hello Azure World");
    }
}
