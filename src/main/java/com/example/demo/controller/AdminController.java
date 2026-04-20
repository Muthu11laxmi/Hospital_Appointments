package com.example.demo.controller;



import com.example.demo.dto.DoctorRequest;
import com.example.demo.entity.Doctor;
import com.example.demo.service.DoctorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")

public class AdminController {

    private final DoctorService doctorService;

    public AdminController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping("/create-doctor")
    public Doctor createDoctor(@RequestBody DoctorRequest request,
                               @RequestHeader("role") String role) {

//        System.out.println("ROLE: " + role);

        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new RuntimeException("Access denied ❌");
        }

        try {
            return doctorService.createDoctor(request);
        } catch (Exception e) {
            e.printStackTrace();  // 🔥 VERY IMPORTANT
            throw new RuntimeException("Doctor creation failed");
        }
    }
}