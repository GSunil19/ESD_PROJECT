package com.esd.repository;

import com.esd.entity.SpecialisationCourse;
import com.esd.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpecialisationCourseRepository extends JpaRepository<SpecialisationCourse, Long> {
    List<SpecialisationCourse> findByCourse(Course course);
}

