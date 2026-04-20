package com.example.demo.dto;

public class DoctorRequest {

    private String name;
    private String email;
    private String password;
    private String specialization;
    private Integer experience;

    // ✅ GETTERS
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getSpecialization() {
        return specialization;
    }
    public Integer getExperience() {
        return experience;
    }

    // ✅ SETTERS
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public void setExperience(Integer experience) {
        this.experience = experience;
    }
}