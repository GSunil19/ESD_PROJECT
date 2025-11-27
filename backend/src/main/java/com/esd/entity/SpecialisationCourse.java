package com.esd.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Specialisation_Course")
public class SpecialisationCourse {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "specialisation_id", referencedColumnName = "specialisation_id")
    private Specialisation specialisation;
    
    @ManyToOne
    @JoinColumn(name = "course_id", referencedColumnName = "course_id")
    private Course course;
    
    public SpecialisationCourse() {
    }
    
    public SpecialisationCourse(Specialisation specialisation, Course course) {
        this.specialisation = specialisation;
        this.course = course;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Specialisation getSpecialisation() {
        return specialisation;
    }
    
    public void setSpecialisation(Specialisation specialisation) {
        this.specialisation = specialisation;
    }
    
    public Course getCourse() {
        return course;
    }
    
    public void setCourse(Course course) {
        this.course = course;
    }
}

