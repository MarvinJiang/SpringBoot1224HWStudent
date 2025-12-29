package com.studentmanagement.mapper;

import com.studentmanagement.dto.StudentDto;
import com.studentmanagement.entity.Student;

public class StudentMapper {

    // Convert Student JPA Entity to StudentDto
    public static StudentDto mapToStudentDto(Student student) {
        return new StudentDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }

    // Convert StudentDto to Student JPA Entity
    public static Student mapToStudent(StudentDto studentDto) {
        return new Student(
                studentDto.getId(),
                studentDto.getFirstName(),
                studentDto.getLastName(),
                studentDto.getEmail()
        );
    }
}

