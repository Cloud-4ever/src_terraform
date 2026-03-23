package com.shopeasy.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "ShopEasy API server is running.");
        response.put("health", "/api/health");
        response.put("products", "/api/products");
        response.put("auth", "/api/auth/login");
        return ResponseEntity.ok(response);
    }
}
