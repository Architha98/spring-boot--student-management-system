package com.studentmanagement.studentmanagement.repository;

import com.studentmanagement.studentmanagement.entity.Student;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {
    List<Student> findByName(String name);

    @Query("SELECT s FROM Student s WHERE s.course = :course")
    List<Student> getStudentsByCourse(String course);

    //search by name
    @Query("SELECT s from Student s where s.name Like %:name%")
    List<Student> searchByName(@Param("name") String name);

    //SPring wil l create the query for us custom query
    Optional<Student> findByNameAndCourse(String name, String course);

    boolean existsByNameAndCourse(String name , String course);

    List<Student> findAllByNameAndCourse(String name, String course);

    //    List<Student> findByNameOrOrderByAgeAsc(String name);
}
