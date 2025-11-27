package com.esd.controller;

import com.esd.dto.StudentDTO;
import com.esd.dto.TimetableEntryDTO;
import com.esd.service.FacultyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
@Tag(name = "Faculty Controller", description = "APIs for faculty operations including login, timetable, and student management")
public class FacultyController {
    
    @Autowired
    private FacultyService facultyService;
    
    @Operation(
        summary = "Get Faculty Timetable",
        description = "Retrieve the complete timetable for a faculty member. " +
                      "Returns all courses taught by the faculty with their schedules, room numbers, and specializations."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Timetable retrieved successfully",
            content = @Content(schema = @Schema(implementation = TimetableEntryDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Faculty not found"
        )
    })
    @GetMapping("/{facultyId}/timetable")
    public ResponseEntity<?> getTimetable(
            @Parameter(description = "ID of the faculty member", required = true, example = "1")
            @PathVariable Long facultyId) {
        try {
            List<TimetableEntryDTO> timetable = facultyService.getFacultyTimetable(facultyId);
            return ResponseEntity.ok(timetable);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error loading timetable: " + e.getMessage());
        }
    }
    
    @Operation(
        summary = "Get Students by Course",
        description = "Retrieve all students enrolled in a specific course. " +
                      "Only returns students if the faculty member teaches the specified course."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Students retrieved successfully",
            content = @Content(schema = @Schema(implementation = StudentDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Faculty or course not found, or faculty does not teach this course"
        )
    })
    @GetMapping("/{facultyId}/courses/{courseId}/students")
    public ResponseEntity<List<StudentDTO>> getStudentsByCourse(
            @Parameter(description = "ID of the faculty member", required = true, example = "1")
            @PathVariable Long facultyId,
            @Parameter(description = "ID of the course", required = true, example = "1")
            @PathVariable Long courseId) {
        List<StudentDTO> students = facultyService.getStudentsByCourse(courseId, facultyId);
        return ResponseEntity.ok(students);
    }
}

