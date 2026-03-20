package com.sprk.student_microservice.mapper;


import com.sprk.student_microservice.dto.StudentDto;
import com.sprk.student_microservice.dto.StudentFileDto;
import com.sprk.student_microservice.entity.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    //    StudentFileDto mapInfotoDto(Student student);
    Student mapDtotoInfo(StudentFileDto studentFileDto);
    StudentDto mapstudentInfotostudentDto(Student student);
    Student mapstudDtotoInfo(
            StudentDto studentDto);
}
