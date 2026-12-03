
package com.example.task1.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.task1.Model.StudentEntity;
import com.example.task1.Service.StudentService;

@RestController
public class StudentController {

    public final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public String name() {
        return "Hello world";
    }

    @PostMapping("/api/students")
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    @GetMapping("/api/students")
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/api/students/{id}")
    public StudentEntity getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    @DeleteMapping("/api/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        try {
            service.deleteStudentById(id);
            return "Deleted successfully";
        } catch (Exception e) {
            return "Error deleting student";
        }
    }

    @PutMapping("/api/students/{id}")
    public StudentEntity updateStudent(
            @PathVariable int id,
            @RequestBody StudentEntity student) {
        return service.updateStudent(id, student);
    }
}
