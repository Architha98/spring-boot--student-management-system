package com.studentmanagement.studentmanagement.service;

import com.studentmanagement.studentmanagement.dto.StudentDto;
import com.studentmanagement.studentmanagement.entity.Address;
import com.studentmanagement.studentmanagement.entity.Student;
import com.studentmanagement.studentmanagement.entity.University;
import com.studentmanagement.studentmanagement.exceptions.DuplicateStudentException;
import com.studentmanagement.studentmanagement.exceptions.StudentNotFoundException;
import com.studentmanagement.studentmanagement.repository.StudentRepo;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private ModelMapper modelMapper;

    private static final Logger log =
            LoggerFactory.getLogger(StudentService.class);

    //create student object
    public StudentDto saveStudent(StudentDto studentDto) {
        // DTO -> Entity

        if(studentDto==null || studentDto.getName().isEmpty()){
            throw new IllegalArgumentException("student name cannot be empty");
        }

        log.info("Creating student: {}", studentDto.getName());
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setCourse(studentDto.getCourse());
        student.setAge(studentDto.getAge());

        Address address = studentDto.getAddress();

        if (address != null) {
            address.setStudent(student);
            student.setAddress(address);
        }

        //add university

        List<University> universities = studentDto.getUniversity();
        if (universities != null) {
            for (University university : universities) {
                university.setStudent(student);
            }
            student.setUniversity(universities);
        }

     // Save to DB
        Student savedStudent  = studentRepo.save(student);

        //entity -> dto
        StudentDto responseDto = new StudentDto();
        responseDto.setName(savedStudent.getName());
        responseDto.setCourse(savedStudent.getCourse());
        responseDto.setAge(savedStudent.getAge());
        responseDto.setAddress(savedStudent.getAddress());
        responseDto.setUniversity(savedStudent.getUniversity());
        log.info("Student saved");
        log.info("Student saved successfully with id: {}",
                savedStudent.getId());
        return responseDto;
    }

    public StudentDto getStudent(int id) {
        Student student= studentRepo.findById(id)
//                .orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " not found"));
                .orElseThrow(() -> {
                    log.error("Student not found with id {}", id);
                    return new StudentNotFoundException(
                            "Student not found");
                });
        return modelMapper.map(student,StudentDto.class);
    }

    public Student updateStudent(int id, Student student) {
        Student studentNotFound = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        studentNotFound.setName(student.getName());
        studentNotFound.setCourse(student.getCourse());
        studentNotFound.setAge(student.getAge());
        return studentRepo.save(studentNotFound);
    }

    public List<StudentDto> getAllStudent() {
        List<Student> students = studentRepo.findAll();
        return students.stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    public List<Student> getStudentsByName(String name) {
        return studentRepo.findByName(name);
    }

   public List<Student> getStudentsByCourse(String course){
        return studentRepo.getStudentsByCourse(course);
   }

   public List<Student> searchByName(String name){
        return studentRepo.searchByName(name);
    }

    //paging & sorting
    public Page<Student> findAll(Pageable pageable) {
        return studentRepo.findAll(pageable);
    }

    //custom query
//    public Student getNameAndCours(String name, String course) {
//
//        return studentRepo.findByNameAndCourse(name, course)
//                .orElseThrow(() -> {
//                    log.error("Student not found with name {} and course {}", name, course);
//                    return new StudentNotFoundException(
//                            "Student not found for the provided name & course");
//                });
//    }


    public Student getNameAndCourse(String name, String course) {

        List<Student> students =
                studentRepo.findAllByNameAndCourse(name, course);

        if (students.isEmpty()) {
            throw new StudentNotFoundException("Student not found");
        }

        if (students.size() > 1) {
            throw new DuplicateStudentException(
                    "Multiple students found with same name and course");
        }

        return students.get(0);
    }
    public Student validatesDuplicates(Student student) {
        if(studentRepo.existsByNameAndCourse(student.getName(), student.getCourse())){
            throw new DuplicateStudentException("Student with name exists");
        }
        return studentRepo.save(student);
    }
}
