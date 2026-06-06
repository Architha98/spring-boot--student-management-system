package com.studentmanagement.studentmanagement.repository;

import com.studentmanagement.studentmanagement.entity.University;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UniversityRepo extends JpaRepository<University, Long> {
}
