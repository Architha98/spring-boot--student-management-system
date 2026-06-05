package com.studentmanagement.studentmanagement.controller;

import com.studentmanagement.studentmanagement.entity.Address;
import com.studentmanagement.studentmanagement.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping("/{studId}/address")
    public ResponseEntity<Address> addAddress(@PathVariable Long studId, @RequestBody Address address){
        return ResponseEntity.ok(addressService.addAddress(studId,address));
    }

    @GetMapping
    public String hello(){
        return "hello spring boot";
    }

}
