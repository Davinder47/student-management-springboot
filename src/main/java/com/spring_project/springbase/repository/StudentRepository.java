package com.spring_project.springbase.repository;

import com.spring_project.springbase.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository //Spring Component for database operations
public interface StudentRepository extends JpaRepository<Student,Long> {
    //This is JpaRepository
}
