package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    private String notes;

    // 🔹 Constructors
    public Prescription() {}

    public Prescription(Long id, Appointment appointment, String notes) {
        this.id = id;
        this.appointment = appointment;
        this.notes = notes;
    }

    // 🔹 Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}