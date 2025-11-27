package com.esd.service;

import com.esd.dto.LoginResponse;
import com.esd.dto.StudentDTO;
import com.esd.dto.TimetableEntryDTO;
import com.esd.entity.*;
import com.esd.mapper.EmployeeMapper;
import com.esd.mapper.StudentMapper;
import com.esd.mapper.TimetableMapper;
import com.esd.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FacultyService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private FacultyCourseRepository facultyCourseRepository;
    
    @Autowired
    private CourseScheduleRepository courseScheduleRepository;
    
    @Autowired
    private SpecialisationCourseRepository specialisationCourseRepository;
    
    @Autowired
    private StudentCourseRepository studentCourseRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private TimetableMapper timetableMapper;
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private EmployeeMapper employeeMapper;
    
    public LoginResponse validateOAuthEmail(String email) {
        // Check if email starts with "faculty."
        if (email == null || !email.toLowerCase().startsWith("faculty.")) {
            return employeeMapper.toLoginResponseFailed("Access denied. Only employees with email prefix 'faculty.' are allowed.");
        }
        
        // Normalize email to lowercase for lookup
        String normalizedEmail = email.toLowerCase().trim();
        
        // Find employee by email (case-insensitive)
        Optional<Employee> employee = employeeRepository.findByEmailIgnoreCase(normalizedEmail);
        
        if (employee.isPresent()) {
            return employeeMapper.toLoginResponse(employee.get());
        } else {
            // Try exact match as fallback
            employee = employeeRepository.findByEmail(email);
            if (employee.isPresent()) {
                return employeeMapper.toLoginResponse(employee.get());
            }
            return employeeMapper.toLoginResponseFailed("Email '" + email + "' not found in employee database. Please contact administrator.");
        }
    }
    
    public List<TimetableEntryDTO> getFacultyTimetable(Long facultyId) {
        try {
            Optional<Employee> faculty = employeeRepository.findById(facultyId);
            
            if (faculty.isEmpty()) {
                return new ArrayList<>();
            }
            
            List<FacultyCourse> facultyCourses = facultyCourseRepository.findByFaculty(faculty.get());
            List<TimetableEntryDTO> timetable = new ArrayList<>();
            
            for (FacultyCourse fc : facultyCourses) {
                if (fc == null || fc.getCourse() == null) {
                    continue;
                }
                
                Course course = fc.getCourse();
                List<CourseSchedule> schedules = courseScheduleRepository.findByCourse(course);
                if (schedules == null) {
                    schedules = new ArrayList<>();
                }
                
                // Get specialisations for this course
                List<SpecialisationCourse> specCourses = specialisationCourseRepository.findByCourse(course);
                if (specCourses == null) {
                    specCourses = new ArrayList<>();
                }
                
                // Use mapper to convert to DTOs - only if schedules exist
                if (!schedules.isEmpty()) {
                    List<TimetableEntryDTO> courseEntries = timetableMapper.toDTOList(course, schedules, specCourses);
                    if (courseEntries != null) {
                        timetable.addAll(courseEntries);
                    }
                }
            }
            
            return timetable;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error loading timetable: " + e.getMessage(), e);
        }
    }
    
    public List<StudentDTO> getStudentsByCourse(Long courseId, Long facultyId) {
        // Verify that the faculty teaches this course
        Optional<Employee> faculty = employeeRepository.findById(facultyId);
        Optional<Course> course = courseRepository.findById(courseId);
        
        if (faculty.isEmpty() || course.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Check if this faculty teaches the course
        List<FacultyCourse> facultyCourses = facultyCourseRepository.findByFaculty(faculty.get());
        boolean facultyTeachesCourse = facultyCourses.stream()
            .anyMatch(fc -> fc.getCourse().getCourseId().equals(courseId));
        
        if (!facultyTeachesCourse) {
            return new ArrayList<>();
        }
        
        // Get all students enrolled in this course
        List<StudentCourse> studentCourses = studentCourseRepository.findByCourse(course.get());
        List<Student> students = studentCourses.stream()
            .map(StudentCourse::getStudent)
            .collect(Collectors.toList());
        
        return studentMapper.toDTOList(students);
    }
}

