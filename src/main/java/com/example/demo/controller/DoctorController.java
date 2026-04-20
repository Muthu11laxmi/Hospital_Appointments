package com.example.demo.controller;

import com.example.demo.entity.Doctor;

import com.example.demo.service.DoctorService;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

//    @PostMapping("/{userId}")
//    public Doctor createDoctor(@PathVariable Long userId,
//                               @RequestBody Doctor doctor) {
//        return doctorService.createDoctor(userId, doctor);
//    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    // ✅ Get Doctor entity by User ID (used after login to resolve Doctor.id)
    @GetMapping("/user/{userId}")
    public Doctor getDoctorByUserId(@PathVariable Long userId) {
        return doctorService.getDoctorByUserId(userId);
    }
}