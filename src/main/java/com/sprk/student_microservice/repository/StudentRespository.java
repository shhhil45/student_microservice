package com.sprk.student_microservice.repository;


import com.sprk.student_microservice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRespository extends JpaRepository<Student,Long> {
    Optional<Student>findByUserName(String username);
    Optional<Student> findByEmail(String email);

}
