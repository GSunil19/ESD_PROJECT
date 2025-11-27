package com.esd.repository;

import com.esd.entity.FacultyCourse;
import com.esd.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacultyCourseRepository extends JpaRepository<FacultyCourse, Long> {
    List<FacultyCourse> findByFaculty(Employee faculty);
}

