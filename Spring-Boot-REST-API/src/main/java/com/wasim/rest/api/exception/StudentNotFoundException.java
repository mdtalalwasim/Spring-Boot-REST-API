package com.wasim.rest.api.exception;

public class StudentNotFoundException extends RuntimeException{
    private final Long studentId;
    public StudentNotFoundException(Long studentId){
        super("Student with ID " + studentId + " was not found.");
        this.studentId = studentId;
    }
    public Long getStudentId() {
        return studentId;
    }
}
