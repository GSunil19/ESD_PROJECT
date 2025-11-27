package com.esd.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Faculty_Courses")
public class FacultyCourse {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "faculty", referencedColumnName = "employee_id")
    private Employee faculty;
    
    @ManyToOne
    @JoinColumn(name = "course_id", referencedColumnName = "course_id")
    private Course course;
    
    public FacultyCourse() {
    }
    
    public FacultyCourse(Employee faculty, Course course) {
        this.faculty = faculty;
        this.course = course;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Employee getFaculty() {
        return faculty;
    }
    
    public void setFaculty(Employee faculty) {
        this.faculty = faculty;
    }
    
    public Course getCourse() {
        return course;
    }
    
    public void setCourse(Course course) {
        this.course = course;
    }
}

