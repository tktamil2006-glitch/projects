
package com.example.task1.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task1.DAO.StudentDAO;
import com.example.task1.Model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    // Insert student
    public StudentEntity addStudent(StudentEntity student) {
        return dao.save(student);
    }

    // Get all students
    public List<StudentEntity> getAllStudents() {
        return dao.findAll();
    }

    // Get student by ID
    public StudentEntity getStudentById(int id) {
        return dao.findById(id);
    }

    // Update student by ID
    public StudentEntity updateStudent(int id, StudentEntity student) {
        return dao.updateStudent(id, student);
    }

    // Delete student by ID
    public void deleteStudentById(int id) {
        dao.deleteStudentById(id);
    }

}
