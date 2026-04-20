package com.example.demo.dto;



public class PrescriptionRequest {

    private Long appointmentId;
    private String notes;

    // ✅ Constructor
    public PrescriptionRequest() {}

    // ✅ Getters & Setters
    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}