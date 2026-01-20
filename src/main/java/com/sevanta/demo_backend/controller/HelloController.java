package com.sevanta.demo_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Menandakan bahwa class ini akan menangani request web (API)
public class HelloController {

    // Endpoint ini akan aktif saat user mengakses URL: http://localhost:8080/api/halo
    @GetMapping("/api/halo") 
    public String sapaUser() {
        return "Halo! Backend Spring Boot Anda berhasil berjalan.";
    }
}