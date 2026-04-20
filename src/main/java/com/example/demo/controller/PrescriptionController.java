package com.example.demo.controller;


import com.example.demo.dto.*;
import com.example.demo.entity.Prescription;
import com.example.demo.service.PrescriptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @PostMapping
    public Prescription addPrescription(@RequestBody PrescriptionRequest request) {
        return prescriptionService.addPrescription(
                request.getAppointmentId(),
                request.getNotes()
        );
    }

    // ✅ GET PRESCRIPTION BY APPOINTMENT
    @GetMapping("/{appointmentId}")
    public Prescription getPrescription(@PathVariable Long appointmentId) {
        return prescriptionService.getByAppointment(appointmentId);
    }
}