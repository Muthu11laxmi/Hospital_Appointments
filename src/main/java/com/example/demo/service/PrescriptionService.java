package com.example.demo.service;



import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.stereotype.Service;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository,
                               AppointmentRepository appointmentRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.appointmentRepository = appointmentRepository;
    }

    // ✅ CREATE PRESCRIPTION
    public Prescription addPrescription(Long appointmentId, String notes) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        // Optional: prevent duplicate prescription
        prescriptionRepository.findByAppointment(appointment)
                .ifPresent(p -> {
                    throw new RuntimeException("Prescription already exists for this appointment");
                });

        Prescription prescription = new Prescription();
        prescription.setAppointment(appointment);
        prescription.setNotes(notes);

        return prescriptionRepository.save(prescription);
    }

    // ✅ GET PRESCRIPTION BY APPOINTMENT
    public Prescription getByAppointment(Long appointmentId) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        return prescriptionRepository.findByAppointment(appointment)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
    }
}