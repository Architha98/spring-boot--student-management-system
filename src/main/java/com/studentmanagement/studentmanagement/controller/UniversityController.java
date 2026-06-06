package com.studentmanagement.studentmanagement.controller;

import com.studentmanagement.studentmanagement.entity.Address;
import com.studentmanagement.studentmanagement.entity.University;
import com.studentmanagement.studentmanagement.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/university")
public class UniversityController {

    @Autowired
    private UniversityService universityService;

    @PostMapping("/{studId}")
    public ResponseEntity<University> addUniversity(@PathVariable Long studId, @RequestBody University university){
        return ResponseEntity.ok(universityService.addUniversity(studId,university));
    }

}
