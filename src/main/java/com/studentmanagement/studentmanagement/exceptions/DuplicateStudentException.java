package com.studentmanagement.studentmanagement.exceptions;

public class DuplicateStudentException extends RuntimeException{
    public DuplicateStudentException(String message) {
        super("Student already exists with the given name");
    }

}
