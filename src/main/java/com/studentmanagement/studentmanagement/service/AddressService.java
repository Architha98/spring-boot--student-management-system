package com.studentmanagement.studentmanagement.service;


import com.studentmanagement.studentmanagement.entity.Address;
import com.studentmanagement.studentmanagement.entity.Student;
import com.studentmanagement.studentmanagement.repository.AddresRepo;
import com.studentmanagement.studentmanagement.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressService {

    @Autowired
    private AddresRepo addresRepo;

    @Autowired
    private StudentRepo studentRepo;

    public Address addAddress(Long studId, Address address) {
        Optional<Student> studentOptional = studentRepo.findById(Math.toIntExact(studId));
        if(studentOptional.isPresent()){
            Student stud = studentOptional.get();
            address.setStudent(stud);
            return addresRepo.save(address);
        }
     else {
         throw new RuntimeException("Student not found with id: " + studId);
        }
    }
}
