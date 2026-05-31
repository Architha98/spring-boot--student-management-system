package com.studentmanagement.studentmanagement.service;

import com.studentmanagement.studentmanagement.dto.StudentDto;
import com.studentmanagement.studentmanagement.entity.Student;
import com.studentmanagement.studentmanagement.repository.StudentRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private ModelMapper modelMapper;

    //create student object
    public StudentDto saveStudent(StudentDto studentDto) {
        // DTO -> Entity

        Student student = new Student();
        student.setName(studentDto.getName());
        student.setCourse(studentDto.getCourse());
        student.setAge(studentDto.getAge());
     // Save to DB
        Student savedStudent  = studentRepo.save(student);

        //entity -> dto
        StudentDto responseDto = new StudentDto();
        responseDto.setName(savedStudent.getName());
        responseDto.setCourse(savedStudent.getCourse());
        responseDto.setAge(savedStudent.getAge());

        return responseDto;
    }

    public StudentDto getStudent(int id) {
        Student student= studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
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
}
