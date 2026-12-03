
package com.example.task1.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.task1.Model.StudentEntity;
import com.example.task1.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    // Insert student
    public StudentEntity save(StudentEntity student) {
        return repository.save(student);
    }

    // Read all students
    public List<StudentEntity> findAll() {
        return repository.findAll();
    }

    // Read student by ID
    public StudentEntity findById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // Update student by ID
   
public StudentEntity updateStudent(int id, StudentEntity student) {

    StudentEntity oldData = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found"));

    oldData.setStudentName(student.getStudentName());
    oldData.setEmail(student.getEmail());
    oldData.setPhoneNumber(student.getPhoneNumber());
    oldData.setDepartment(student.getDepartment());
    oldData.setYear(student.getYear());
    oldData.setAdmissionDate(student.getAdmissionDate());
    oldData.setFeeStatus(student.getFeeStatus());

    return repository.save(oldData);
}


    // Delete student by ID
    public void deleteStudentById(int id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Student not found");
        }

        repository.deleteById(id);
    }
}
