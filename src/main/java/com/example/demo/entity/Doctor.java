package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String specialization;

    private int experience;

    public Doctor() {}

    // ID
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // USER
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    // SPECIALIZATION ✅
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    // EXPERIENCE ✅
    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }
}