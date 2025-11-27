package com.esd.mapper;

import com.esd.dto.TimetableEntryDTO;
import com.esd.entity.Course;
import com.esd.entity.CourseSchedule;
import com.esd.entity.SpecialisationCourse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TimetableMapper {
    
    public TimetableEntryDTO toDTO(Course course, CourseSchedule schedule, List<SpecialisationCourse> specialisationCourses) {
        if (course == null || schedule == null) {
            return null;
        }
        
        TimetableEntryDTO dto = new TimetableEntryDTO();
        dto.setCourseId(course.getCourseId());
        dto.setCourseCode(course.getCode());
        dto.setCourseName(course.getName());
        dto.setYear(course.getYear());
        dto.setTerm(course.getTerm());
        dto.setCredits(course.getCredits());
        dto.setDay(schedule.getDay());
        dto.setTime(schedule.getTime());
        dto.setRoom(schedule.getRoom());
        
        // Map specialisations - handle null case
        if (specialisationCourses != null && !specialisationCourses.isEmpty()) {
            List<String> specialisations = specialisationCourses.stream()
                .filter(sc -> sc != null && sc.getSpecialisation() != null)
                .map(sc -> sc.getSpecialisation().getName())
                .filter(name -> name != null)
                .collect(Collectors.toList());
            dto.setSpecialisations(specialisations);
        } else {
            dto.setSpecialisations(new ArrayList<>());
        }
        
        return dto;
    }
    
    public List<TimetableEntryDTO> toDTOList(Course course, List<CourseSchedule> schedules, List<SpecialisationCourse> specialisationCourses) {
        if (course == null || schedules == null || schedules.isEmpty()) {
            return new ArrayList<>();
        }
        
        return schedules.stream()
            .filter(schedule -> schedule != null)
            .map(schedule -> toDTO(course, schedule, specialisationCourses))
            .filter(dto -> dto != null)
            .collect(Collectors.toList());
    }
}

