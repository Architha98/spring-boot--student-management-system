package com.studentmanagement.studentmanagement.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentCongi {
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
