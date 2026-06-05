package com.studentmanagement.studentmanagement.dto;


import com.studentmanagement.studentmanagement.entity.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private String name;
    private String course;
    private Integer age;
    private Address address;
}
