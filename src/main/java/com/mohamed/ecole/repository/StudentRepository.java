package com.mohamed.ecole.repository;

import com.mohamed.ecole.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    
}
