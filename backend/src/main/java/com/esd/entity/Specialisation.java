package com.esd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "Specialisation")
public class Specialisation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "specialisation_id")
    private Long specialisationId;
    
    @NotBlank
    @Column(name = "name")
    private String name;
    
    @NotNull
    @Column(name = "credits_required")
    private Integer creditsRequired;
    
    public Specialisation() {
    }
    
    public Specialisation(String name, Integer creditsRequired) {
        this.name = name;
        this.creditsRequired = creditsRequired;
    }
    
    // Getters and Setters
    public Long getSpecialisationId() {
        return specialisationId;
    }
    
    public void setSpecialisationId(Long specialisationId) {
        this.specialisationId = specialisationId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Integer getCreditsRequired() {
        return creditsRequired;
    }
    
    public void setCreditsRequired(Integer creditsRequired) {
        this.creditsRequired = creditsRequired;
    }
}

