package com.esd.mapper;

import com.esd.dto.StudentDTO;
import com.esd.entity.Student;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentMapper {
    
    public StudentDTO toDTO(Student student) {
        if (student == null) {
            return null;
        }
        
        return new StudentDTO(
            student.getStudentId(),
            student.getFirstName(),
            student.getLastName(),
            student.getRollNumber(),
            student.getEmail()
        );
    }
    
    public List<StudentDTO> toDTOList(List<Student> students) {
        if (students == null) {
            return List.of();
        }
        
        return students.stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
}

