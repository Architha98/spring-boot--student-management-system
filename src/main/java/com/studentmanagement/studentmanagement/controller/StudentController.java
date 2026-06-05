package com.studentmanagement.studentmanagement.controller;


import com.studentmanagement.studentmanagement.dto.StudentDto;
import com.studentmanagement.studentmanagement.entity.Student;
import com.studentmanagement.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody StudentDto student){
     return new ResponseEntity<>(studentService.saveStudent(student),HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable int id) {
        return new ResponseEntity<>(studentService.getStudent(id),HttpStatus.OK);
    }

    //get all students
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent() {
        return new ResponseEntity<>(studentService.getAllStudent(),HttpStatus.OK);
    }


    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student student) {

        return studentService.updateStudent(id, student);
    }

    @GetMapping("/name/{studname}")
    public ResponseEntity<List<Student>> getStudentsByName(@PathVariable(name = "studname") String name) {
        return new ResponseEntity<>(studentService.getStudentsByName(name), HttpStatus.OK);
    }

   // getStudentsByCourse

    @GetMapping("/course/{courseName}")
    public ResponseEntity<List<Student>> getStudentsByCourse(@PathVariable(name = "courseName") String course) {
        return new ResponseEntity<>(studentService.getStudentsByCourse(course), HttpStatus.OK);
    }

    //searchByName
    @GetMapping("/search/{name}")
    public ResponseEntity<List<Student>> searchByName(@PathVariable String name) {
        return new ResponseEntity<>(studentService.searchByName(name), HttpStatus.OK);
    }

    //page & sort
    @GetMapping("/pages")
    public Page<Student> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "0") int size
            ) {
     //   Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size);
        return studentService.findAll(pageable);
    }

    //get name and course
    @GetMapping("/{name}/{course}")
    public ResponseEntity<Student> getNameAndCourse(@PathVariable String name, @PathVariable String course){
      return new ResponseEntity<>(studentService.getNameAndCourse(name,course),HttpStatus.OK);
    }

    //duplicates
    @PostMapping("/duplicates")
    public ResponseEntity<Student> validatesDuplicates(@RequestBody Student student){
        return new ResponseEntity<>(studentService.validatesDuplicates(student),HttpStatus.CREATED);
    }
}
