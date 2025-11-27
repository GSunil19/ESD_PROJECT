package com.esd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "Courses")
public class Course {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long courseId;
    
    @NotBlank
    @Column(name = "code")
    private String code;
    
    @NotBlank
    @Column(name = "name")
    private String name;
    
    @NotNull
    @Column(name = "year")
    private Integer year;
    
    @NotBlank
    @Column(name = "term")
    private String term;
    
    @NotNull
    @Column(name = "credits")
    private Integer credits;
    
    @NotNull
    @Column(name = "capacity")
    private Integer capacity;
    
    public Course() {
    }
    
    public Course(String code, String name, Integer year, String term, Integer credits, Integer capacity) {
        this.code = code;
        this.name = name;
        this.year = year;
        this.term = term;
        this.credits = credits;
        this.capacity = capacity;
    }
    
    // Getters and Setters
    public Long getCourseId() {
        return courseId;
    }
    
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Integer getYear() {
        return year;
    }
    
    public void setYear(Integer year) {
        this.year = year;
    }
    
    public String getTerm() {
        return term;
    }
    
    public void setTerm(String term) {
        this.term = term;
    }
    
    public Integer getCredits() {
        return credits;
    }
    
    public void setCredits(Integer credits) {
        this.credits = credits;
    }
    
    public Integer getCapacity() {
        return capacity;
    }
    
    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
}

