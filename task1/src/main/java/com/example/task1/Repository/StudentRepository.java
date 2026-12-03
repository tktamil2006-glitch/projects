package com.example.task1.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task1.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

}
